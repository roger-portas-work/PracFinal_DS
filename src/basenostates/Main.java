package basenostates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Before executing enable assertions :
// https://se-education.org/guides/tutorials/intellijUsefulSettings.html

public class Main {
  private static final Logger logger = LoggerFactory.getLogger(Main.class);

  public static void main(String[] args) {

    logger.trace("Entering main");
    DirectoryAreas.getInstance().makeAreas();
    DirectoryDoors.getInstance().makeDoors();
    DirectoryUserGroups.getInstance().makeUserGroups();
    Clock.getInstance().startClock();
    new WebServer();
  }
}
