# riyadhmetroproject 
# 🚇 Riyadh Metro Management System (RMS)

The **Riyadh Metro Management System (RMS)** is a Java-based application developed as a core requirement for the **Data Structures course at Imam Mohammad Ibn Saud Islamic University (IMSIU)**. The project simulates and manages key operational components of the Riyadh Metro by applying fundamental and advanced data structures in a practical, real-world context.

The system is designed with a strong focus on **efficiency, correctness, and scalability**, ensuring that each subsystem is implemented using the most suitable data structure for its responsibilities.

---

## 🧩 System Overview

The RMS consists of **four main subsystems**, each addressing a specific operational aspect of the metro network:

1. Maintenance Management
2. Metro Network Modeling
3. Station Directory
4. Ticketing and Passenger Management

Each subsystem demonstrates a deliberate data-structure choice aligned with performance requirements.

---

## ⚙️ System Architecture & Data Structures

### 1️⃣ Maintenance Management Subsystem

**Core Function**
Prioritizing, tracking, and dispatching maintenance requests based on urgency.

**Data Structure Used**
**Max Heap (Priority Queue)** – implemented using an array-based heap (`AHeap<Key, E>`).

**Implementation Details**

* Each maintenance request is assigned a priority key (e.g., Critical = 4, High = 3, Medium = 2, Low = 1).
* The heap always maintains the request with the highest priority at the root.

**Rationale**

* Access to the most urgent request in **O(1)** time (peek).
* Efficient insertion and removal in **O(log n)** time.
* Ideal for time-sensitive maintenance operations where urgency is critical.

---

### 2️⃣ Metro Network Subsystem (Route Modeling)

**Core Function**
Modeling metro lines and enabling efficient travel-time calculations between stations.

**Data Structure Used**
**Circular Doubly Linked List (`CircularDoublyLinkedList<E>`)**

**Implementation Details**

* Each station is represented as a node.
* The last station links back to the first, forming a circular structure.
* Each node maintains references to both the next and previous stations.

**Rationale**

* **Circular topology** accurately reflects the loop-based structure of metro lines.
* **Bidirectional traversal** allows efficient movement in both clockwise and counterclockwise directions.
* Enables accurate calculation of the **shortest travel time** between two stations on the same line.

---

### 3️⃣ Station Directory Subsystem

**Core Function**
Maintaining a searchable directory of all metro stations using unique station IDs.

**Data Structure Used**
**Binary Search Tree (BST)**

**Implementation Details**

* Each station is stored using its unique ID as the key.
* Supports insert, search, update, delete, and range-query operations.

**Rationale**

* Efficient station lookup and management.
* Average-case time complexity of **O(log n)** for search, insertion, and deletion (assuming reasonable balance).
* Supports advanced queries such as:

  * Checking station existence
  * Finding minimum and maximum station IDs
  * Retrieving stations within a specific ID range

---

### 4️⃣ Ticketing and Passenger Subsystem

**Core Function**
Managing passenger flow at ticketing machines.

**Data Structure Used**
**Queue (FIFO)** – implemented using a circular array queue.

**Implementation Details**

* Passengers are enqueued as they arrive.
* Passengers are dequeued in the exact order of arrival.

**Rationale**

* Ensures **fairness** through First-In, First-Out (FIFO) behavior.
* Accurately models real-world ticketing and service queues.
* Prevents starvation and maintains operational integrity.

---

## ✨ Key Features

* **Priority-Based Dispatching**
  Maintenance tasks are processed according to urgency using a Max Heap.

* **Dynamic Metro Network Management**
  Full CRUD (Create, Read, Update, Delete) operations for stations within circular metro lines.

* **Shortest Route Time Calculation**
  Computes the minimum travel time between two stations on the same circular line.

* **Efficient Station Indexing**
  Fast and reliable station lookup using a Binary Search Tree.

* **Fair Passenger Handling**
  FIFO-based ticketing system ensures orderly passenger service.

---

## 🎯 Educational Objectives

This project demonstrates:

* Practical application of abstract data structures
* Trade-off analysis in data structure selection
* Real-world modeling using algorithmic thinking
* Modular system design and clean separation of concerns

---

## 🏫 Academic Context

* **Course:** Data Structures
* **Institution:** Imam Mohammad Ibn Saud Islamic University (IMSIU)
* **Language:** Java

---

## 📌 Conclusion

The Riyadh Metro Management System (RMS) showcases how classical data structures can be effectively combined to build a realistic and efficient management system. Each subsystem is optimized for its task, resulting in a coherent and high-performance simulation of metro operations.

---

## 🛠️ Tools & Technologies Used

<p align="left">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/IDE-Visual%20Studio%20Code-blue?style=for-the-badge&logo=visualstudiocode&logoColor=white"/>
  <img src="https://img.shields.io/badge/Version%20Control-Git-black?style=for-the-badge&logo=git&logoColor=white"/>
  <img src="https://img.shields.io/badge/Platform-GitHub-lightgrey?style=for-the-badge&logo=github&logoColor=black"/>
</p>

### Development Environment
- **Programming Language:** Java  
- **IDE:** Visual Studio Code  
- **Version Control:** Git  
- **Repository Hosting:** GitHub  

---
