class MyCalendarTwo {
    List<int []> bookings;
    List<int []> overlaps;
    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }
    
    public boolean book(int startTime, int endTime) {
        for(int event[] : overlaps)
        {
            if(startTime < event[1] && endTime > event[0]){
                return false;
            }
        }

        for(int event[] : bookings){
            int s = Math.max(startTime,event[0]);
            int e = Math.min(endTime,event[1]);

            if(s < e){
                overlaps.add(new int[]{s,e});
            }
        }
        bookings.add(new int[]{startTime,endTime});
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */