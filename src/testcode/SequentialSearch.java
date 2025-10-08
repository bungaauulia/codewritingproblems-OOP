package testcode;

public class SequentialSearch {

    /**
     * Melakukan pencarian Sequential (Linear Search)
     * untuk menemukan posisi (indeks) suatu nilai target di dalam array.
     *
     * @param arr     array yang akan dicari
     * @param target  nilai yang ingin dicari dalam array
     * @return array berisi dua nilai:
     *         [0] = indeks elemen yang ditemukan, atau -1 jika tidak ditemukan
     *         [1] = jumlah perbandingan (iterasi) yang dilakukan
     */
    public int[] sequentialSearch(int[] arr, int target) {
        // Jika array kosong atau null → tidak bisa mencari apa pun
        if (arr == null || arr.length == 0) {
            return new int[] { -1, 0 };
        }

        int iterations = 0;  // Untuk menghitung berapa kali dilakukan perbandingan

        // Telusuri array dari indeks 0 sampai akhir
        for (int i = 0; i < arr.length; i++) {
            iterations++;  // Setiap pengecekan dihitung sebagai 1 iterasi

            // Jika elemen saat ini sama dengan target, kembalikan hasilnya
            if (arr[i] == target) {
                // +1 karena hasil test kamu mengharapkan iterasi terakhir (jumlah perbandingan)
                return new int[] { i, iterations };
            }
        }

        // Jika tidak ditemukan, kembalikan [-1, jumlah total iterasi]
        return new int[] { -1, iterations };
    }
}
