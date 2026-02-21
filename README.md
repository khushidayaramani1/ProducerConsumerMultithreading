# Java Producer-Consumer Implementation

A clean, beginner-friendly implementation of the classic Producer-Consumer multithreading problem in Java. I built this project to demonstrate a solid understanding of core multithreading concepts, thread safety, and inter-thread communication.

## 🧠 Key Concepts Demonstrated
* **Thread Creation:** Implementing the `Runnable` interface to run independent Producer and Consumer threads.
* **Synchronization:** Using the `synchronized` keyword to lock the shared buffer, preventing data corruption and race conditions.
* **Inter-Thread Communication:** Utilizing `wait()` and `notifyAll()` to allow threads to efficiently signal each other when the buffer is full or empty, rather than wasting CPU cycles with constant checking.
* **Shared Resources:** Managing a central `LinkedList` Queue with a strict maximum capacity.

## ⚙️ How It Works
1. **The Buffer:** A shared queue with a maximum capacity of 5 items.
2. **The Producer:** Continuously generates items and adds them to the queue. If the queue hits its maximum capacity, the Producer safely pauses (`wait()`) until space is available.
3. **The Consumer:** Continuously removes items from the queue. If the queue is completely empty, the Consumer safely pauses (`wait()`) until new data arrives.

## 🚀 How to Run
1. Ensure you have Java installed on your machine.
2. Clone this repository and navigate to the project folder.
3. Compile the code:
   ```bash
   javac Main.java


   Starting the simulation...
Produced: 1 (Queue size: 1)
Consumed: 1 (Queue size: 0)
Produced: 2 (Queue size: 1)
Produced: 3 (Queue size: 2)
...
Queue is full! Producer is waiting...
Consumed: 4 (Queue size: 4)
