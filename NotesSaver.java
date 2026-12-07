import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
   
    public class NotesSaver {
     public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        
        String[] notes = new String[100]; 
        int totalSaved = 0; 

        while (true) {
            System.out.print("How many notes do you want to add? ");
            int readings = keyboard.nextInt();
            keyboard.nextLine(); 

            for (int i = 0; i < readings; i++) {
                if (totalSaved >= notes.length) {
                    System.out.println("Note limit (100) reached!");
                    break;
                }
                System.out.print("What do you want to save in note #" + (totalSaved + 1) + "? ");
                notes[totalSaved] = keyboard.nextLine();
                totalSaved++; 
            }

            System.out.println("Type 'exit' to finish or 'continue' to add more:");
            String command = keyboard.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                try (FileWriter writer = new FileWriter("notes.txt", true)) {
                    for (int i = 0; i < totalSaved; i++) {
                        writer.write(notes[i] + "\n");
                    }
                    System.out.println("Exiting. Your notes have been saved to notes.txt!");
                } catch (IOException e) {
                    System.out.println("Error saving notes to file: " + e.getMessage());
                }
                break; 
            }
        }
        keyboard.close();
    }
}
