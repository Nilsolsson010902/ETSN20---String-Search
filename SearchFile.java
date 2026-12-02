import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SearchFile {
    public void search(String filename, String searchTerm){
        Boolean found = false;
        File file = new File(filename);
        try {
            Scanner scanner = new Scanner(file);
            int lineNum = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineNum++;
                if(line.toLowerCase().contains(searchTerm.toLowerCase())) { 
                    System.out.println("String found on line: " + lineNum);
                    found = true;
                }
            }
            if(!found){
                System.out.println("File does not contain string");
            }
        } catch(FileNotFoundException e) { 
                System.out.println("File does not exist");
        }  
    } 
}
