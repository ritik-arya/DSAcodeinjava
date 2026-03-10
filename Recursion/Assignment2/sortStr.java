package Assignment2;

public class sortStr {
    public static void sortString(String strArr[], int si, int ei) {
        // base case
        if (si >= ei)
            return;

        // kam
        int mid = si + (ei - si) / 2;
        sortString(strArr, si, mid);// solve left
        sortString(strArr, mid + 1, ei);// solve right
        merge(strArr, si, mid, ei);

    }

    public static void merge(String strArr[], int si, int mid, int ei) {
        String temp[] = new String[ei - si + 1];
        int i = si;// its for 1 sorted part
        int j = mid + 1;// its for 2 sorted part
        int k = 0;// its for temp

        while (i <= mid && j <= ei) {
            if ((strArr[i].compareTo(strArr[j])) < 0) {
                temp[k++] = strArr[i++];

            } else {
                temp[k++] = strArr[j++];

            }

        }

        while (i <= mid) {// jo strArray bach jayenge us liya hai ki aa strArray of element aa jaye
            temp[k++] = strArr[i++];
        }

        while (j <= ei) {// similarlly
            temp[k++] = strArr[j++];
        }
        // copy temp to acctual strArray
        for (k = 0, i = si; k < temp.length; k++, i++) {
            strArr[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        String str[] = { "sun", "earth", "marsh", "mercury" };
        sortString(str, 0, str.length-1);
        for (String string : str) {
            System.out.print(string +"  ");
            
        }

    }

}
