import java.util.HashMap;

class ScheduleNode {

    public String task_name;
    public String day;
    public String time;
    public ScheduleNode next;

    public ScheduleNode(String task_name, String day, String time) {
        this.task_name = task_name;
        this.day = day;
        this.time = time;
        this.next = null;
    }
}

public class WeeklySchedule {

    private ScheduleNode head;
    private static final HashMap<String, Integer> DAY_MAP = new HashMap<>();

    static {
        DAY_MAP.put("Saturday", 0);
        DAY_MAP.put("Sunday", 1);
        DAY_MAP.put("Monday", 2);
        DAY_MAP.put("Tuesday", 3);
        DAY_MAP.put("Wednesday", 4);
        DAY_MAP.put("Thursday", 5);
        DAY_MAP.put("Friday", 6);
    }

    public WeeklySchedule() {
        this.head = null;
    }

    private int getDayRank(String day) {
        return DAY_MAP.getOrDefault(day, 100);
    }

    private boolean isEarlier(ScheduleNode node1, ScheduleNode node2) {
        int rank1 = getDayRank(node1.day);
        int rank2 = getDayRank(node2.day);

        if (rank1 < rank2) {
            return true;
        }
        if (rank1 > rank2) {
            return false;
        }

        return node1.time.compareTo(node2.time) <= 0;
    }

    public void add_task(String task_name, String day, String time) {
        ScheduleNode newNode = new ScheduleNode(task_name, day, time);

        if (head == null || isEarlier(newNode, head)) {
            newNode.next = head;
            head = newNode;
            return;
        }

        ScheduleNode current = head.next;
        ScheduleNode previous = head;

        while (current != null && isEarlier(current, newNode)) {
            previous = current;
            current = current.next;
        }

        newNode.next = current;
        previous.next = newNode;
    }

    public void display_schedule() {
        ScheduleNode current = head;
        if (current == null) {
            System.out.println("برنامه هفتگی خالی است.");
            return;
        }

        while (current != null) {
            System.out.println(current.day + ", " + current.time + ": " + current.task_name);
            current = current.next;
        }
    }

        public static void main(String[] args) {
            WeeklySchedule scheduler = new WeeklySchedule();

            scheduler.add_task("Team Meeting", "Monday", "11:00");
            scheduler.add_task("Study Session", "Saturday", "09:30");
            scheduler.add_task("Workout", "Monday", "08:00");
            scheduler.add_task("Project Submission", "Saturday", "14:00");
            scheduler.add_task("Grocery Shopping", "Saturday", "09:30");
            scheduler.add_task("Dentist Appointment", "Wednesday", "16:00");

            System.out.println("Sorted Weekly Schedule:");
            scheduler.display_schedule();
        }
    }
