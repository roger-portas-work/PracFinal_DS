package basenostates;

// Defines the interface for Visitor pattern, enabling operations
// on Space and Partition objects, separates algorithm from the object structure.
public interface Visitor {
  void visitSpace(Space space);

  void visitPartition(Partition partition);
}
