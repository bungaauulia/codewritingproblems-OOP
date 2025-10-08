package testcode;

public class BubbleSort {

    /**
     * Melakukan algoritma Bubble Sort sebagian atau sepenuhnya
     * tergantung dari jumlah iterasi (iterations) yang diberikan.
     *
     * @param arr array yang akan diurutkan
     * @param iterations jumlah iterasi yang akan dilakukan
     * @return array hasil pengurutan setelah sejumlah iterasi
     */
    public int[] bubbleSort(int[] arr, int iterations) {
        // Cek jika array kosong atau null → langsung kembalikan
        if (arr == null || arr.length == 0) {
            return arr;
        }

        // Jika jumlah iterasi negatif atau nol → tidak dilakukan pengurutan
        if (iterations <= 0) {
            return arr;
        }

        int n = arr.length;

        // Lakukan bubble sort sebanyak 'iterations' kali
        // tapi tidak lebih dari n-1 karena setelah itu array sudah terurut
        for (int i = 0; i < Math.min(iterations, n - 1); i++) {

            // Setiap iterasi, elemen terbesar "menggelembung" ke posisi akhir
            for (int j = 0; j < n - 1 - i; j++) {

                // Jika elemen kiri lebih besar dari elemen kanan → tukar posisi
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Kembalikan array hasil pengurutan sebagian/penuh
        return arr;
    }
}
