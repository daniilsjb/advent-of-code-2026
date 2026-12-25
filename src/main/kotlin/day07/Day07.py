import re
from fractions import Fraction

RE_AT = re.compile(r"(\w+) is at (\d+),(\d+)")
RE_FROM = re.compile(r"(\w+) is ([+-]\d+),([+-]\d+) from (\w+)")
RE_BETWEEN = re.compile(r"(\w+) is between (\w+) and (\w+)")


def parse(text):
    """Turn each line into ({symbol: coefficient}, (rhs_x, rhs_y))."""
    for line in text.splitlines():
        line = line.strip()
        if not line:
            continue

        if m := RE_AT.match(line):        # A = (x, y)
            coefs = {m[1]: 1}
            rhs = (int(m[2]), int(m[3]))
        elif m := RE_FROM.match(line):    # A - B = (x, y)
            coefs = {m[1]: 1, m[4]: -1}
            rhs = (int(m[2]), int(m[3]))
        elif m := RE_BETWEEN.match(line): # 2A - B - C = 0
            coefs = {m[1]: 2, m[2]: -1, m[3]: -1}
            rhs = (0, 0)
        else:
            raise ValueError(f"can't parse {line!r}")

        coefs = {s: Fraction(c) for s, c in coefs.items() if c}
        yield coefs, (Fraction(rhs[0]), Fraction(rhs[1]))


def solve_for(targets, text):
    # pivots[p] = (row, (rx, ry)) means p + sum(row[s] * s) = (rx, ry),
    # where row only contains non-pivot (free) symbols.
    pivots = {}

    for coefs, (rx, ry) in parse(text):
        # Substitute in everything already solved
        for s in [s for s in coefs if s in pivots]:
            c = coefs.pop(s)
            prow, (px, py) = pivots[s]
            for ps, pc in prow.items():
                coefs[ps] = coefs.get(ps, 0) - c * pc
            rx -= c * px
            ry -= c * py

        coefs = {s: c for s, c in coefs.items() if c}
        if not coefs:
            continue  # redundant equation

        # Make one symbol of this row a new pivot
        p, k = next(iter(coefs.items()))
        row = {t: c / k for t, c in coefs.items() if t != p}
        rx, ry = rx / k, ry / k

        # Eliminate p from the existing pivot rows
        for q, (qrow, (qx, qy)) in pivots.items():
            if p in qrow:
                c = qrow.pop(p)
                for ps, v in row.items():
                    qrow[ps] = qrow.get(ps, 0) - c * v
                    if not qrow[ps]:
                        del qrow[ps]
                pivots[q] = (qrow, (qx - c * rx, qy - c * ry))

        pivots[p] = (row, (rx, ry))

    results = {}
    for target in targets:
        _, (x, y) = pivots[target]
        results[target] = f"{x},{y}"

    return results

with open("./Day07.txt") as f:
    results = solve_for(["SHOVEL", "X"], f.read())

print(f"Part 1: {results["SHOVEL"]}")
print(f"Part 2: {results["X"]}")
