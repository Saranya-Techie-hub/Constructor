package Constructor;

class Subject
{
    private String subID;
    private String subName;
    private int maxMarks;
    private int marksObtain;
    public Subject(String subID, String subName)
    {
        this.subID = subID;
        this.subName = subName;
    }
    public Subject(String subID, String subName, int maxMarks, int marksObtain)
    {
        this.subID = subID;
        this.subName = subName;
        setMaxMarks(maxMarks);
        setMarksObtain(marksObtain);
    }
    public String getSubID() { return subID;}
    public String getSubName() { return subName;}
    public int getmaxMarks() { return maxMarks;}
    public int getMarksObtain() { return marksObtain;}
    public void setMaxMarks(int mm)
    {
        maxMarks = mm;
    }
    public void setMarksObtain(int m)
    {
        marksObtain = m;
    }
    public boolean isQualified()
    {
        return marksObtain >= maxMarks/10*4;
    }
    public String toString()
    {
        return "Subject ID: "+subID+"\n"+"Subject Name: "+subName+"\n"+"Maximum Marks: "
                +maxMarks+"\n"+"Marks Obtain: "+marksObtain;
    }
}

public class ArrayOfObject {

    public static void main(String[] args) {
        Subject sub[] = new Subject[3];
        sub[0] = new Subject("M101", "DSA", 100, 98);
        sub[1] = new Subject("M102", "Computer NetWorks", 200, 80);
        sub[2] = new Subject ("M103", "Operating Systems", 150, 56);
        for(Subject s : sub)
        {
            System.out.println(s);
            if(s.isQualified())
                System.out.println("Qualified in "+s.getSubName());
            else
                System.out.println("Not Qualified in "+s.getSubName());
            System.out.println("====================================");
        }
        //System.out.println(sub[1].isQualified());
    }
    
}