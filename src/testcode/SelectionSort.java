package testcode;

public class SelectionSort {

    /**
     * Melakukan algoritma Selection Sort sebagian atau sepenuhnya,
     * tergantung pada jumlah iterasi yang diberikan.
     * 
     * @param arr array yang akan diurutkan
     * @param iterations jumlah iterasi pengurutan
     * @return array hasil pengurutan setelah sejumlah iterasi
     */
    public int[] selectionSort(int[] arr, int iterations) {
        // Jika array kosong atau null → langsung kembalikan tanpa diproses
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Jika iterasi kurang dari atau sama dengan 0 → tidak ada pengurutan
        if (iterations <= 0) {
            return arr;
        }

        int n = arr.length;

        // Lakukan proses selection sort sebanyak 'iterations' kali
        // tapi jangan melebihi n - 1 karena setelah itu array sudah terurut
        for (int i = 0; i < Math.min(iterations, n - 1); i++) {
            int minIndex = i; // asumsi elemen terkecil ada di posisi i

            // Cari elemen terkecil di sisa array (dari i+1 sampai akhir)
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // simpan indeks elemen terkecil baru
                }
            }

            // Tukar elemen terkecil yang ditemukan dengan posisi ke-i
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Kembalikan array hasil pengurutan sebagian/penuh
        return arr;
    }
}
