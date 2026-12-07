# satellite (Week 03, Home work 1)

Refactored version: one class, only static methods, every method at most 6-7 lines.

- `findEdge(start, step, byRow)` is the one method that determines x1, x2, y1 and y2.
- `readImage(reader)` is the one method that reads both the old and the new image.

Run: `java -cp target/classes satellite.Satellite [inputfile]` (default: `input.txt`)

Input: N (rows) and M (columns) on one line or on two lines, then the old image, then the new image.

Test inputs are in `tests/` (t01 ... t17). Expected results:

| file | output |
|---|---|
| t01_sample | 1 2 2 4 |
| t02_same | The two images are the same |
| t03_one_cell | 3 4 3 4 |
| t04_corners | 1 1 5 6 |
| t05_whole_image | 1 1 3 3 |
| t06_single_pixel_diff | 1 1 1 1 |
| t07_single_pixel_same | The two images are the same |
| t08_last_row_only | 4 1 4 5 |
| t09_first_col_only | 1 1 4 1 |
| t10_one_row | 1 3 1 3 |
| t11_one_column | 3 1 3 1 |
| t17_header_on_one_line | 1 2 2 4 |

(t12 ... t16 are random tests, checked against an independent brute-force calculation.)
