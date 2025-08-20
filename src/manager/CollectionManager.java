package manager;

import model.LabWork;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedList;

/**
 * Manages the collection of LabWork objects.
 */
public class CollectionManager {
    private final LinkedList<LabWork> labWorks;
    private final LocalDateTime initTime;

    public CollectionManager() {
        this.labWorks = new LinkedList<>();
        this.initTime = LocalDateTime.now();
    }

    public void addLabWork(LabWork labWork) {
        labWorks.add(labWork);
        Collections.sort(labWorks); // uses compareTo
    }

    public LinkedList<LabWork> getAll() {
        return labWorks;
    }

    public void clear() {
        labWorks.clear();
    }

    public int size() {
        return labWorks.size();
    }

    public LocalDateTime getInitTime() {
        return initTime;
    }

    // TODO: Add more methods later (remove_by_id, update, etc.)

    public void removeById(long id) {
        labWorks.removeIf(lw -> lw.getId() == id);
    }

    public LabWork getById(long id) {
        return labWorks.stream().filter(lw -> lw.getId() == id).findFirst().orElse(null);
    }

    public void updateById(long id, LabWork newLabWork) {
        for (int i = 0; i < labWorks.size(); i++) {
            if (labWorks.get(i).getId() == id) {
                labWorks.set(i, newLabWork);
                break;
            }
        }
    }

}
