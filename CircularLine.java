/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */class CircularLine { // تم إزالة <t>

    int countS = 0;
    private CircularDoublyLinkedList<Station> line; // تم استخدام قائمة واحدة لتمثيل الخط
    private String lineName;

    public CircularLine(String name) {
        this.lineName = name;
        this.line = new CircularDoublyLinkedList<>();
        initializeStations(name); // دالة مساعدة لتهيئة المحطات
    }

    // دالة مساعدة لتهيئة الخطوط
    private void initializeStations(String name) {
        switch (name) {
            case "Line 1 (Orange Line)":
                // Add stations to Line 1 (Orange Line)
                line.addLast(new Station("Makkah Road"));
                line.addLast(new Station("Prince Turki"));
                line.addLast(new Station("Education City"));
                line.addLast(new Station("Hittin"));
                line.addLast(new Station("Khurais"));
                break;
            case "Line 2 (Yellow Line)":
                // Add stations to Line 2 (Yellow Line)
                line.addLast(new Station("Riyadh Park"));
                line.addLast(new Station("King Salman Park"));
                line.addLast(new Station("Sports Boulevard"));
                line.addLast(new Station("Western Ring Road"));
                break;
            case "Line 3 (Green Line)":
                // Add stations to Line 3 (Green Line)
                line.addLast(new Station("Riyadh Zoo"));
                line.addLast(new Station("Malaz"));
                line.addLast(new Station("Imam Saud University"));
                line.addLast(new Station("Eastern Ring Road"));
                break;
            default:
                System.out.println("Unknown Metro Line: " + name);
                break;
        }
        countS = line.size();
    }
    
    public CircularDoublyLinkedList<Station> getLine() {
        return line;
    }
    
    public String getLineName() {
        return lineName;
    }

    public void AddStationAtBeginning(Station station) {
        line.addFirst(station);
        countS++;

    }

    public void AddStationAtEnd(Station station) {
        line.addLast(station); // تم تعديلها لتصبح addLast
        countS++;
    }

    public void InsertStationBetweenTwoStations(Station station, int index) {
        line.add(index, station);
        countS++; // تم إضافة زيادة العداد
    }

    public void RemoveStation(Station station) {
        // هذه الدالة تحتاج أن تجد المحطة أولاً، ولأن CircularDoublyLinkedList
        // لا تحتوي على دالة لحذف كائن (Station) مباشرة، سنكتفي بإزالة العنصر الأول إذا تطابق.
        // يوصى بتعديل CircularDoublyLinkedList لدعم الحذف حسب قيمة الكائن.
        if (line.first() != null && line.first().equals(station)) {
            line.removeFirst();
            countS--;
        } else {
             System.out.println("Removal by Station object is not fully supported or station not found at the head.");
        }
    }

    public void FindStation(Station station) {
        boolean found = line.search(station);
        System.out.println("Station " + station.getName() + (found ? " found" : " not found") + " on " + lineName);
    }

    public void DisplayForward() { // تم إزالة المعامل CircularDoublyLinkedList
        System.out.println("Stations on " + lineName + ":");
        line.print();
    }

    public void DisplayBackward() {
        // تحتاج إلى تنفيذ منطق طباعة عكسية في CircularDoublyLinkedList
        System.out.println("Displaying backward is not yet implemented.");
    }

    public int CountStations() {

        return countS;

    }

    // دالة مساعدة للتنقل الداخلي وحساب الوقت
    private int calculateTime(Station start, Station end, boolean includeStopDelay) {
        int totalTime = 0;

        if (line.isEmpty() || !line.search(start) || !line.search(end)) {
             System.out.println("Start or End station not found on " + lineName);
             return -1; 
        }
        
        // إعادة استخدام مؤشر التنقل الداخلي (curr) في CircularDoublyLinkedList
        line.moveToStart();
        Station current = line.getValue();
        boolean foundStart = false;
        int stops = 0; // لحساب عدد المحطات التي تتوقف عندها

        // التكرار الدائري
        for(int i=0; i < line.size(); i++){
            
            if (current.getName().equals(start.getName())) {
                foundStart = true;
                // لا تحسب زمن التوقف في محطة البداية
                line.next();
                current = line.getValue();
                continue;
            }
            
            if (foundStart) {
                if (current.getName().equals(end.getName())) {
                    break; // توقف عند الوصول إلى محطة النهاية
                }
                
                totalTime += current.getTime(); // وقت السفر بين المحطة الحالية والتالية
                stops++;

            }

            line.next();
            current = line.getValue();
        }
        
        if (includeStopDelay) {
            return totalTime + (stops * 2); // إضافة تأخير 2 دقيقة لكل توقف
        } else {
            return totalTime;
        }
    }
    
    public int getTotalTimeBetweenStations(Station start, Station end) {
        return calculateTime(start, end, false);
    }

    public int DurationTimeBetweenTwoStations(Station start, Station end) { // تم إزالة المعامل line
        // تفترض هذه الدالة أن "DurationTime" تعني وقت السفر + وقت التوقف (دقيقتين لكل محطة)
        return calculateTime(start, end, true);
    }

    public void BackToLinesSelection() { // تم إزالة المعامل CircularDoublyLinkedList
        line.moveToStart();
    }

    void insertStationAtIndex(Station newStationInsert, int indexInsert) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}