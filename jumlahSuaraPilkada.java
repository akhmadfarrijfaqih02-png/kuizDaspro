public class jumlahSuaraPilkada {
    public static void main(String[] args) {
        int [][] suara = {
            {1200, 1500, 1300}, // Suara kandidat A di 3 wilayah
            {1100, 1600, 1400}  // Suara kandidat B di 3 wilayah
        };
       int totalSuaraA = 0;
       int totalSuaraB = 0;

        for (int i = 0; i < suara[0]. length; i++) {
            totalSuaraA += suara[0][i];
            totalSuaraB += suara[1][i];
            
           // Menampilkan suara per wilayah
            System.out.println("Wilayah " + (i + 1) + ":");
            System.out.println("Suara kandidat A: " + suara[0][i]);
            System.out.println("Suara kandidat B: " + suara[1][i]);
            System.out.println();

             //persentase suara
            int totalSuaraWilayah = suara[0][i] + suara[1][i];
            double persentaseA = (suara[0][i] / (double) totalSuaraWilayah) * 100;
            double persentaseB = (suara[1][i] / (double) totalSuaraWilayah) * 100;
            System.out.printf("Persentase suara kandidat A di wilayah %d: %.2f%%\n", (i + 1), persentaseA);
            System.out.printf("Persentase suara kandidat B di wilayah %d: %.2f%%\n", (i + 1), persentaseB);
            System.out.println();

            //pemenang pilkada keseluruhan
            if (i == suara[0].length - 1) {
                System.out.print("pemenang pilkada dengan suara terbanyak adalah: ");
                if (totalSuaraA > totalSuaraB) {
                    System.out.println("Kandidat A");
                } else if (totalSuaraB > totalSuaraA) {
                    System.out.println("Kandidat B");
                
                
        
            }
        
            

            System.out.println("Total suara kandidat A: " + totalSuaraA);
            System.out.println("Total suara kandidat B: " + totalSuaraB);


    


        }


    }
}

 
    }
    
        
        
    
