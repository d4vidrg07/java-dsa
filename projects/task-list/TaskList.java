public class TaskList extends BaseContainer{

    public int TimeSpent;

    public TaskList(){
        super();
    }

    public void addTask(Task task){
        Node newNode = new Node(task);
        //if empty
        if (first == null){
            first = last = newNode;
            return;
        }
        //otherwise
        Node pointer = first;
        while(pointer.next != null){
            pointer = pointer.next;
        }
        pointer.next = newNode;
        last = newNode;
    }

    public Task getTask(int position){
        if (first == null){
            return null;
        }
        Node pointer = first;
        int index = 0;
        while (index < position){
            pointer = pointer.next;
            index++;
        }
        if (pointer == null){
            return null;
        }
        return pointer.value;
    }

    public Task taskCompleted(int position){
        if (first == null){
            return null;
        }

        if (position == 0){
            Task task = first.value;
            first = first.next;
            if (first == null){
                last = null;
            }
            TimeSpent += task.duration;
            return task;
        }
        Node pointer = first;
        int index = 0;
        while (pointer.next != null && index < position - 1){
            pointer = pointer.next;
            index++;
        }
        if (pointer.next == null){
            return null;
        }
        Task task = pointer.next.value;
        pointer.next = pointer.next.next;
        TimeSpent += pointer.value.duration;
        return task;
    }

    //total = loop with a counter
    public int getTimeLeft(){
        int total = 0;
        Node pointer = first;
        if (first == null){
            return 0;
        }
        while(pointer != null){
            total += pointer.value.duration;
            pointer = pointer.next;
        }
        return total;

    }

    //iterate and, if completed, add to the counter
    public int getTimeSpent(){
        return TimeSpent;
    }
}
