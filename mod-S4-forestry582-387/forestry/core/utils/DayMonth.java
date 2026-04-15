// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.text.DateFormatSymbols;
import java.util.Calendar;

public class DayMonth
{
    public final int day;
    public final int month;
    
    public DayMonth() {
        this.day = Calendar.getInstance().get(5);
        this.month = Calendar.getInstance().get(2) + 1;
    }
    
    public DayMonth(final int day, final int month) {
        this.day = day;
        this.month = month;
    }
    
    public boolean between(final DayMonth start, final DayMonth end) {
        if (this.equals(start) || this.equals(end)) {
            return true;
        }
        if (start.month > end.month) {
            return this.after(start) || this.before(end);
        }
        return this.after(start) && this.before(end);
    }
    
    public boolean before(final DayMonth other) {
        return other.month > this.month || (other.month >= this.month && this.day < other.day);
    }
    
    public boolean after(final DayMonth other) {
        return other.month < this.month || (other.month <= this.month && this.day > other.day);
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.day;
        hash = 89 * hash + this.month;
        return hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final DayMonth other = (DayMonth)obj;
        return this.day == other.day && this.month == other.month;
    }
    
    @Override
    public String toString() {
        final String monthName = new DateFormatSymbols().getMonths()[this.month - 1];
        return monthName + ' ' + this.day;
    }
}
