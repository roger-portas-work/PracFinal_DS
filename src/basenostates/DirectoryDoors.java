package basenostates;

import java.util.ArrayList;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// This class manages all doors in the building, linking spaces and enabling access to them by ID.
// Implements the Singleton pattern to ensure a single instance manages the creation of doors.
// Provides functionality to initialize doors and maintain their connections between spaces.

public final class DirectoryDoors {
  private static final Logger logger = LoggerFactory.getLogger(DirectoryAreas.class);
  private static ArrayList<Door> allDoors;

  private static DirectoryDoors uniqueInstance = null;

  public static DirectoryDoors getInstance() {
    if (uniqueInstance == null) {
      uniqueInstance = new DirectoryDoors();
    }
    return uniqueInstance;
  }

  public void makeDoors() {

    logger.info("Initializing doors.");

    //Here we get all spaces
    //We're looking for area in DirectoryAreas class with the ID's
    // Then we do a casting because the result is the type of Area
    logger.debug("Fetching spaces from DirectoryAreas.");
    Space exterior = (Space) DirectoryAreas.findAreaById("exterior");
    Space parking = (Space) DirectoryAreas.findAreaById("parking");
    Space stairs = (Space) DirectoryAreas.findAreaById("stairs");
    Space hall = (Space) DirectoryAreas.findAreaById("hall");
    Space room1 = (Space) DirectoryAreas.findAreaById("room1");
    Space room2 = (Space) DirectoryAreas.findAreaById("room2");
    Space corridor = (Space) DirectoryAreas.findAreaById("corridor");
    Space room3 = (Space) DirectoryAreas.findAreaById("room3");
    Space it = (Space) DirectoryAreas.findAreaById("IT");
    logger.debug("Spaces retrieved successfully");

    //we create Door instances, with ID, and then we have spaces that are between with doors
    //per example, Door D2 connect stairs with parking
    logger.debug("Creating door instances");
    Door d1 = new Door("D1", exterior, parking);
    Door d2 = new Door("D2", stairs, parking);
    Door d3 = new Door("D3", exterior, hall);
    Door d4 = new Door("D4", stairs, hall);
    Door d5 = new Door("D5", hall, room1);
    Door d6 = new Door("D6", hall, room2);
    Door d7 = new Door("D7", stairs, corridor);
    Door d8 = new Door("D8", corridor, room3);
    Door d9 = new Door("D9", corridor, it);

    allDoors = new ArrayList<>(Arrays.asList(d1, d2, d3, d4, d5, d6, d7, d8, d9));
    logger.info("Doors initialized successfully");
  }

  public static ArrayList<Door> getAllDoors() {
    logger.debug("Retrieving all doors");
    logger.info("Total doors found: " + allDoors.size());
    return allDoors;
  }

}
