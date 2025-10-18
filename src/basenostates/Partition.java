package basenostates;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Represent a composite node in the building's hierarchy, following the Composite pattern.
// A partition groups multiple areas, which can include both partitions (subgroups)
// and spaces (leaf nodes). Implements abstract methods from Area for manage child areas
// and traverse the hierarchy. Partition are used to represent groupings,
// such as floors which contain multiple rooms or corridors.

public class Partition extends Area {

  private static final Logger logger = LoggerFactory.getLogger(Partition.class);
  private final ArrayList<Area> areas;

  @SuppressWarnings("checkstyle:LineLength")
  public Partition(String id, String description, Partition father) {
    super(id, description, father);
    if (father != null) {
      logger.info("Partition created with id: " + id + " ,description: " + description + " ,father " + father.getId());
    } else {
      logger.warn("Partition created with id: " + id + " ,description: " + description + " but no father was provided");
    }
    this.areas = new ArrayList<>();
  }

  public void addArea(Area area) {
    areas.add(area);
    logger.info("Added area with id: " + area.getId() + " to partition with id: " + this.id);
  }

  public ArrayList<Area> getAreas() {
    return areas;
  }

  public void acceptVisitor(Visitor visitor) {
    visitor.visitPartition(this);
    for (Area area : areas) {
      area.acceptVisitor(visitor);
    }

  }

  public String toString() {
    return "Partition{id='" + id + "', description=" + description + "'}";
  }
}
