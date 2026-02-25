public class Bai1{
    static String countVowelsConsonants(String s) {
        int vowels = 0, consonants = 0;
        String vowelSet = "aeiou";

        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                if (vowelSet.indexOf(ch) >= 0) vowels++;
                else consonants++;
            }
        }

        if (vowels > consonants) {
            return "Nguyên âm nhiều hơn (Nguyên âm: " + vowels + ", Phụ âm: " + consonants + ")";
        } else if (consonants > vowels) {
            return "Phụ âm nhiều hơn (Nguyên âm: " + vowels + ", Phụ âm: " + consonants + ")";
        } else {
            return "Bằng nhau (Nguyên âm: " + vowels + ", Phụ âm: " + consonants + ")";
        }
    }

    static class NameResult {
        String normalizedName;
        String username;

        NameResult(String normalizedName, String username) {
            this.normalizedName = normalizedName;
            this.username = username;
        }
    }

    static NameResult normalizeNameAndUsername(String fullName) {
        String trimmed = fullName.trim().replaceAll("\\s+", " ");
        if (trimmed.isEmpty()) {
            return new NameResult("", "");
        }

        String[] parts = trimmed.split(" ");
        for (int i = 0; i < parts.length; i++) {
            String w = parts[i].toLowerCase();
            parts[i] = Character.toUpperCase(w.charAt(0)) + w.substring(1);
        }

        String normalized = String.join(" ", parts);


        String firstName = parts[parts.length - 1];
        StringBuilder initials = new StringBuilder();
        for (int i = 0; i < parts.length - 1; i++) {
            initials.append(parts[i].charAt(0));
        }
        String username = firstName + initials;

        return new NameResult(normalized, username);
    }
    public  static  void main(String[] args){

        System.out.println(countVowelsConsonants("Hello World 2024!"));
        System.out.println(countVowelsConsonants("rikkei edu"));

        NameResult r1 = normalizeNameAndUsername(" nguyen duc ANH ");
        System.out.println("Tên chuẩn: " + r1.normalizedName);
        System.out.println("Username: " + r1.username);

        NameResult r2 = normalizeNameAndUsername("Đinh Thanh Nam");
        System.out.println("Tên chuẩn: " + r2.normalizedName);
        System.out.println("Username: " + r2.username);
    }
}
