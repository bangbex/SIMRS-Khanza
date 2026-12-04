package fungsi;

/**
 *
 * @author bangbex@github.com
 */
public class LogManager {

    public static void logError(Exception e) {
        if (e.getStackTrace().length > 0) {
            StackTraceElement element = e.getStackTrace()[0];

            // Mengambil nama package dan kelas penuh (Contoh: simrskhanza.DlgPeriksaLaboratorium)
            String fullClassName = element.getClassName(); 

            // Memisahkan nama package dan nama kelas saja
            String namaPackage = "";
            String namaKelas = fullClassName;

            if (fullClassName.contains(".")) {
                namaPackage = fullClassName.substring(0, fullClassName.lastIndexOf("."));
                namaKelas = fullClassName.substring(fullClassName.lastIndexOf(".") + 1);
            }

            String namaMethod = element.getMethodName();
            int baris = element.getLineNumber();

            System.out.println("=================================================");
            System.out.println("Package     : " + namaPackage);
            System.out.println("Kelas       : " + namaKelas);
            System.out.println("Method      : " + namaMethod);
            System.out.println("Baris Kode  : " + baris);
            System.out.println("Detail Error: " + e.getMessage());
            System.out.println("=================================================");
        } else {
            System.out.println("Detail Error: " + e);
        }
    }

}
