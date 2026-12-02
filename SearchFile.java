import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SearchFile {
    public void search(String filename, String searchTerm){
        if (searchTerm == null) {
            System.out.println("Filename or search term is empty");
            return;
        }
        String st = searchTerm.toLowerCase();
        boolean found = false;
        File file = new File(filename);
        try {
            Scanner scanner = new Scanner(file);
            int lineNum = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().toLowerCase();
                lineNum++;
                if(line.contains(st)) { 
                    System.out.println(lineNum + ": " + line);                    
                    found = true;
                }
            }
            scanner.close();
            if(!found){
                System.out.println("File does not contain string");
            }

        } catch(FileNotFoundException e) { 
                System.out.println("File does not exist");
        }  
    } 
}
