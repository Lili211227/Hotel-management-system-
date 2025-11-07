package hotelresevationsystem;

import java.util.ArrayList;
import java.util.List;

public class RoomManager {
    private static int NextRoomNumber = 100;
    private static List<Room> rooms = new ArrayList<>();

    public static int getNextRoomNumber() { return NextRoomNumber++; }
    public static void addRoom(Room room) { rooms.add(room); }
    public static List<Room> getRooms() { return rooms; }

    // Find an available room by simple type string: "single", "double", "suite"
    public static Room findAvailableRoomByType(String type) {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                String t = r.getRoomtype().toLowerCase();
                if (type.equalsIgnoreCase("1") || type.contains("single") && t.contains("single")) return r;
                if (type.equalsIgnoreCase("2") || type.contains("double") && t.contains("double")) return r;
                if (type.equalsIgnoreCase("3") || type.contains("suite") && t.contains("suite")) return r;
                // allow numeric input "1","2","3"
                if (type.equals("1") && t.contains("single")) return r;
                if (type.equals("2") && t.contains("double")) return r;
                if (type.equals("3") && t.contains("suite")) return r;
            }
        }
        return null;
    }
}
