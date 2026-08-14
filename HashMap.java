import java.util.Map;

public class HashMap {
   
        public static void main(String[] args) {
        java.util.HashMap<String, Integer> nilai = new java.util.HashMap<>();

        // Tambah pasangan key-value
        nilai.put("Budi", 85);
        nilai.put("Siti", 90);
        nilai.put("Andi", 78);
        nilai.put("Budi", 88); // update — key "Budi" jadi 88 (tidak duplikat key)

        // Akses & info
        // Akses
        System.out.println(nilai.get("Siti"));               // 90
        System.out.println(nilai.getOrDefault("Zara", 0));   // 0 (tidak ada, return default)
        System.out.println(nilai.containsKey("Budi"));        // true
        System.out.println(nilai.containsValue(78));           // true
        System.out.println(nilai.size());
     
        System.out.println("================================");   

        // Loop semua entry
        for (Map.Entry<String, Integer> entry : nilai.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("================================");
        // Loop key saja
        for (String key : nilai.keySet()) {
            System.out.println(key);
        }

        System.out.println("================================");

        // Loop value saja
        for (int val : nilai.values()) {
            System.out.println(val);
        }

        System.out.println("================================");

        // Hapus
        nilai.remove("Andi");
        nilai.remove("Budi", 85); // hapus hanya jika value sesuai
        System.out.println(nilai.get("Budi")); // 88 (tidak dihapus karena value tidak sesuai)

        System.out.println("================================");

        // putIfAbsent — tambah hanya jika key belum ada
        nilai.putIfAbsent("Cici", 75);
        System.out.println(nilai.get("Cici")); // 75

        System.out.println("================================");

        // merge — update atau insert
        nilai.merge("Budi", 5, Integer::sum); // Budi = 88 + 5 = 93
        System.out.println(nilai.get("Budi")); // 93

    }
    }