import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * SalesFile — өдрийн борлуулалтыг CSV файлд хадгалаад буцааж уншина.
 *
 * Файлыг try-with-resources-оор нээ: хэвийн дуусах, return, throw — аль ч тохиолдолд
 * close() автоматаар дуудагдана. IOException нь checked exception тул method-ийн
 * толгойд throws IOException гэж зарласан (эсвэл дуудагч нь өөрөө барьж болно).
 *
 * Файл нь database биш: дүрэм (constraint), transaction, зэрэг бичилт, index байхгүй.
 */
public class SalesFile {

    /**
     * cafe-ийн дараалалд байгаа хүмүүсийг "төрөл,нэр,минут" мөр болгон fileName-д бичнэ.
     */
    public static void save(Cafe cafe, String fileName) throws IOException {
        Path path = Paths.get(fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Customer customer : cafe.getLine()) {
                writer.write(customer.getClass().getSimpleName() + ","
                        + customer.getName() + "," + customer.getServiceMinutes());
                writer.newLine();
            }
        }
    }

    /**
     * Файлын мөрүүдийн тоог буцаана; байхгүй файл бол IOException өөрөө гарна.
     * Талбар нь 3 биш мөр гарвал IllegalArgumentException шиднэ.
     */
    public static int count(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            while (line != null) {
                lineNo = lineNo + 1;
                if (line.split(",").length != 3) {
                    throw new IllegalArgumentException("Мөр " + lineNo + ": гэмтсэн");
                }
                line = reader.readLine();
            }
        }
        return lineNo;
    }
}
