import Item.*;
import Member.Member;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadData {
    private List<Item> inData;
    private List<Member> inMembers;

    public ReadData() {
        inData = new ArrayList<>();
        inMembers = new ArrayList<>();
    }

    public void loadCarFromfile(String DataC) {
        try (BufferedReader br = new BufferedReader(new FileReader(DataC))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    int id              = Integer.parseInt(parts[0].trim());
                    int wheels          = Integer.parseInt(parts[1].trim());
                    String model        = parts[2].trim();
                    boolean available   = Boolean.parseBoolean(parts[3].trim());
                    String name         = parts[4].trim();
                    int price           = Integer.parseInt(parts[5].trim());
                    String type         = parts[6].trim();
                    int seats           = Integer.parseInt(parts[7].trim());

                    Item car = new Car(id, wheels, model, available, name, price, type, seats);
                    inData.add(car);
                } else {
                    System.out.println("Fel format på rad: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Fel vid läsning av filen");
            e.printStackTrace();
        }
    }

    public void loadBikeFromfile(String DataB) {
        try (BufferedReader cr = new BufferedReader(new FileReader(DataB))) {
            String lineB;
            while ((lineB = cr.readLine()) != null) {
                String[] partsB = lineB.split(",");
                if (partsB.length == 8) {
                    int idB             = Integer.parseInt(partsB[0].trim());
                    int wheelsB         = Integer.parseInt(partsB[1].trim());
                    String modelB       = partsB[2].trim();
                    boolean availableB  = Boolean.parseBoolean(partsB[3].trim());
                    String nameB        = partsB[4].trim();
                    int priceB          = Integer.parseInt(partsB[5].trim());
                    boolean isLegal     = Boolean.parseBoolean(partsB[6].trim());
                    int cylinders       = Integer.parseInt(partsB[7].trim());

                    Item motorcycle = new Motorcycle(idB, wheelsB, modelB, availableB, nameB, priceB, isLegal,cylinders);
                    inData.add(motorcycle);
                } else {
                    System.out.println("Fel format på rad: " + lineB);
                }
            }
        } catch (IOException e) {
            System.out.println("Fel vid läsning av filen");
            e.printStackTrace();
        }
    }

    public void loadMemberFromfile(String DataM) {
        try (BufferedReader mr = new BufferedReader(new FileReader(DataM))) {
            String lineM;
            while ((lineM = mr.readLine()) != null) {
                String[]partsM = lineM.split(",");
                if (partsM.length == 3) {
                    int idM         = Integer.parseInt(partsM[0].trim());
                    String nameM    = partsM[0].trim();
                    String levelM   = partsM[0].trim();

                    Member member = new Member(idM, nameM, levelM);
                    inMembers.add(member);
                } else {
                    System.out.println("Fel format på rad: " + lineM);
                }
            }

        } catch (IOException e) {
            System.out.println("Fel vid läsning av filen");
            e.printStackTrace();
        }
    }
}
