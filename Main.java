import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // 1. Вводим число N, N строк и заполняем массив размером N
        int n = in.nextInt();
        in.nextLine();
        
        String[] stroki = new String[n];
        for (int i = 0; i < n; i++) {
            stroki[i] = in.nextLine();
        }
        
        // 2. Сортировка пузырьком (по словам, по гласным, по длине)
        String vseGlasnie = "аеёиоуыэюяАЕЁИОУЫЭЮЯaeiouyAEIOUY";
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                
                // считаем слова в левой строке
                int slova1 = 0;
                for (int k = 0; k < stroki[j].length(); k++) {
                    if (stroki[j].charAt(k) != ' ') {
                        if (k == stroki[j].length() - 1 || stroki[j].charAt(k + 1) == ' ') {
                            slova1++;
                        }
                    }
                }
                
                // считаем слова в правой строке
                int slova2 = 0;
                for (int k = 0; k < stroki[j + 1].length(); k++) {
                    if (stroki[j + 1].charAt(k) != ' ') {
                        if (k == stroki[j + 1].length() - 1 || stroki[j + 1].charAt(k + 1) == ' ') {
                            slova2++;
                        }
                    }
                }
                
                // считаем гласные в левой строке
                int glasnie1 = 0;
                for (int k = 0; k < stroki[j].length(); k++) {
                    char bukva = stroki[j].charAt(k);
                    for (int g = 0; g < vseGlasnie.length(); g++) {
                        if (bukva == vseGlasnie.charAt(g)) {
                            glasnie1++;
                        }
                    }
                }
                
                // считаем гласные в правой строке
                int glasnie2 = 0;
                for (int k = 0; k < stroki[j + 1].length(); k++) {
                    char bukva = stroki[j + 1].charAt(k);
                    for (int g = 0; g < vseGlasnie.length(); g++) {
                        if (bukva == vseGlasnie.charAt(g)) {
                            glasnie2++;
                        }
                    }
                }
                
                // сравниваем 2 строки по 3-ем правилам
                boolean menyat = false;
                if (slova1 > slova2) {
                    menyat = true;
                } 
                else {
                    if (slova1 == slova2 && glasnie1 > glasnie2) {
                        menyat = true;
                    }
                    else {
                        if (slova1 == slova2 && glasnie1 == glasnie2 && stroki[j].length() > stroki[j + 1].length()) {
                            menyat = true;
                        }
                    }
                }
                
                // меняем строки местами
                if (menyat) {
                    String temp = stroki[j];
                    stroki[j] = stroki[j + 1];
                    stroki[j + 1] = temp;
                }
            }
        }
        
        // Вывод отсортированных строк
        for (int i = 0; i < n; i++) {
            System.out.println(stroki[i]);
        }

        // 3. Самая частая буква(без учёта регистра)
        String vesTekst = "";
        for (int i = 0; i < n; i++){ // превращаем все заглавные буквы в строчные + слияние слов/строк в один текст
            for (int j = 0; j < stroki[i].length(); j++){
                char c = stroki[i].charAt(j);
                if ((c >='А' && c <= 'Я') || (c >= 'A' && c <= 'Z')){
                    c = (char)(c+32);
                }
                else{
                    if (c == 'Ё'){
                        c = 'ё';
                    }
                }
                vesTekst += c;
            }
        }
        
        int maxRaz = 0;
        String chastiyeBukvy = "";
        for (int i = 0; i < vesTekst.length(); i++) { // фиксируем букву
            char bukva = vesTekst.charAt(i);

            // проверяем, что символ — это именно буква, а не пробел или знак препинания
            if ((bukva >= 'а' && bukva <= 'я') || bukva == 'ё' || (bukva >= 'a' && bukva <= 'z')) {
                int schetchik = 0; // считаем, сколько раз эта буква встречается во всем тексте
                for (int j = 0; j < vesTekst.length(); j++) {
                    if (vesTekst.charAt(j) == bukva) {
                        schetchik++;
                    }
                }

                if (schetchik > maxRaz) {
                    maxRaz = schetchik;
                    chastiyeBukvy = "" + bukva;
                }
                else {
                    if (schetchik == maxRaz) {
                        // проверяем, не записали ли мы эту букву в ответ уже раньше
                        boolean uzheEst = false;
                        for (int k = 0; k < chastiyeBukvy.length(); k++) {
                            if (chastiyeBukvy.charAt(k) == bukva) {
                                uzheEst = true;
                            }
                        }
                        if (!uzheEst) {
                            chastiyeBukvy += " " + bukva; // если еще не записали, то добавляем через пробел
                        }
                    }
                }
            }
        }
        System.out.println(chastiyeBukvy);
        
        // 4. Палиндромы и их количество
        int kolvoPalindromov = 0; // счетчик найденных строк-палиндромов

        for (int i = 0; i < n; i++) {
            String bezProbelov = ""; // сюда соберем строку без пробелов и маленькими буквами
            for (int j = 0; j < stroki[i].length(); j++) {
                char c = stroki[i].charAt(j);
                if (c != ' ') {
                    if ((c >= 'А' && c <= 'Я') || (c >= 'A' && c <= 'Z')) {
                        c = (char) (c + 32); // переводим большую букву в маленькую
                    }
                    else {
                        if (c == 'Ё') {
                            c = 'ё'; // отдельно меняем 'Ё' на 'ё'
                        }
                    }
                    bezProbelov += c; // приклеиваем букву в очищенную строку
                }
            }

            boolean etoPalindrom = true; // изначально считаем, что строка — палиндром
            if (bezProbelov.length() == 0) {
                etoPalindrom = false; // пустую строку палиндромом не считаем
            }
            else {
                // идем циклом до середины строки и сравниваем буквы с краев к центру
                for (int j = 0; j < bezProbelov.length() / 2; j++) {
                    if (bezProbelov.charAt(j) != bezProbelov.charAt(bezProbelov.length() - 1 - j)) {
                        etoPalindrom = false; // нашли пару разных букв — значит, не палиндром
                    }
                }
            }

            if (etoPalindrom) {
                System.out.println(stroki[i]); // выводим исходную строку на экран
                kolvoPalindromov++; // увеличиваем счетчик палиндромов
            }
        }
        System.out.println(kolvoPalindromov);
        
        // 5. Соединение строк и подсчет слов в итоге
        String itog = ""; // сюда склеим все строки в одну общую
        for (int i = 0; i < n; i++) {
            itog += stroki[i]; // приклеиваем текущую строку

            if (i < n - 1) { // если это НЕ последняя строка в массиве
                char posledniy = stroki[i].charAt(stroki[i].length() - 1); // берем последний символ строки
                // если он не знак препинания, то ставим запятую
                if (posledniy != '.' && posledniy != ',' && posledniy != '!' && posledniy != '?') {
                    itog += ",";
                }
                itog += " "; // добавляем пробел между строками, чтобы слова не слиплись
            }
        }

        // считаем слова в итоговой строке (ищем конец каждого слова перед пробелом)
        int itogSlov = 0;
        for (int i = 0; i < itog.length(); i++) {
            if (itog.charAt(i) != ' ') {
                if (i == itog.length() - 1 || itog.charAt(i + 1) == ' ') {
                    itogSlov++;
                }
            }
        }

        System.out.println(itogSlov);

    }
}
