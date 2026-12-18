package networkAssigment;


class PacketQueue {

    private Packet[] queue;
    private int front;
    private int count;

    PacketQueue() {
        queue = new Packet[4];
        front = 0;
        count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == queue.length;
    }

    public int size() {
        return count;
    }

    public int getCapacity() {
        return queue.length;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {

        if (isEmpty()) return -1;

        return (front + count - 1) % queue.length;
    }

    public void expandCapacity() {

        Packet[] newQueue = new Packet[queue.length * 2];

        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % queue.length];
        }

        queue = newQueue;
        front = 0;

        System.out.println("Capacity expanded to: " + queue.length);
    }

    public void enqueue(Packet packet) {

        if (isFull()) expandCapacity();

        int rear = (front + count) % queue.length;

        queue[rear] = packet;
        count++;

        System.out.println(packet.packetId + " added successfully.");
    }

    public Packet dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        Packet removed = queue[front];

        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;

        if (count == 0) front = 0;

        System.out.println(removed.packetId + " removed.");

        return removed;
    }

    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No packets waiting.");
            return;
        }

        System.out.println("\nWaiting Packets:");

        for (int i = 0; i < count; i++) {
            int index = (front + i) % queue.length;
            System.out.println(queue[index]);
        }
    }
}
