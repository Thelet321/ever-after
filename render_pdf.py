import sys, os
import pymupdf

pdf_path = sys.argv[1]
out_dir = sys.argv[2]
os.makedirs(out_dir, exist_ok=True)

doc = pymupdf.open(pdf_path)
lines = [f"pages: {doc.page_count}"]
for i, page in enumerate(doc):
    pix = page.get_pixmap(dpi=120)
    out_path = os.path.join(out_dir, f"page_{i+1:02d}.png")
    pix.save(out_path)
    text = page.get_text()
    lines.append(f"--- page {i+1} ---")
    lines.append(text[:400])

with open(os.path.join(out_dir, "_text.txt"), "w", encoding="utf-8") as f:
    f.write("\n".join(lines))

sys.stdout.buffer.write(f"done, {doc.page_count} pages\n".encode("utf-8"))
