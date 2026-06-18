# Manual / Not Automatable Notes

Tiga test case tetap dimasukkan ke test suite, tetapi diberi tag `@manual` karena elemen UI yang dibutuhkan tidak ada dalam project yang dikirim.

| ID | Alasan |
|---|---|
| MI-19 | `frontend/admin/about.html` belum memiliki input upload gambar About. |
| MI-20 | `frontend/admin/about.html` belum memiliki input upload gambar About, sehingga validasi format file belum bisa diotomasi. |
| MI-52 | `frontend/admin/contact-info.html` belum memiliki field tautan media sosial. |

Agar tiga test case ini bisa dijalankan otomatis, tambahkan elemen UI dan endpoint terkait, misalnya:

- `input[type=file]#aboutImage`
- validasi ekstensi/mime type gambar
- field social media URL pada Contact Info, misalnya `#instagramUrl`, `#linkedinUrl`, atau `#socialUrl`
