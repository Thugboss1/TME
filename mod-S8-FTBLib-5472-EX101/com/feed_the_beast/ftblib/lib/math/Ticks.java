// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.math;

import com.feed_the_beast.ftblib.lib.util.StringUtils;

public class Ticks
{
    public static final Ticks NO_TICKS;
    public static final Ticks ONE_TICK;
    public static final Ticks SECOND;
    public static final long TICK_MS;
    public static final Ticks MINUTE;
    public static final Ticks HOUR;
    public static final Ticks DAY;
    public static final Ticks WEEK;
    private final long ticks;
    
    public static Ticks get(final long ticks) {
        if (ticks == 0L) {
            return Ticks.NO_TICKS;
        }
        if (ticks == 1L) {
            return Ticks.ONE_TICK;
        }
        return new Ticks(Math.max(0L, ticks));
    }
    
    public static Ticks getFromMillis(final long millis) {
        return get(millis / Ticks.TICK_MS);
    }
    
    public static Ticks get(final String value) throws NumberFormatException {
        if (value.isEmpty() || value.equals("0s")) {
            return Ticks.NO_TICKS;
        }
        if (value.length() == 2 && value.charAt(0) == '1') {
            switch (value.charAt(1)) {
                case 'T':
                case 't': {
                    return Ticks.ONE_TICK;
                }
                case 'S':
                case 's': {
                    return Ticks.SECOND;
                }
                case 'M':
                case 'm': {
                    return Ticks.MINUTE;
                }
                case 'H':
                case 'h': {
                    return Ticks.HOUR;
                }
                case 'D':
                case 'd': {
                    return Ticks.DAY;
                }
                case 'W':
                case 'w': {
                    return Ticks.WEEK;
                }
            }
        }
        Ticks ticks = Ticks.NO_TICKS;
        for (final String s : value.split(" ")) {
            if (!s.isEmpty()) {
                try {
                    switch (s.charAt(s.length() - 1)) {
                        case 'T':
                        case 't': {
                            ticks = ticks.add(Long.parseLong(s.substring(0, s.length() - 1)));
                            break;
                        }
                        case 'S':
                        case 's': {
                            ticks = ticks.add(Ticks.SECOND.x(Long.parseLong(s.substring(0, s.length() - 1))));
                            break;
                        }
                        case 'M':
                        case 'm': {
                            ticks = ticks.add(Ticks.MINUTE.x(Long.parseLong(s.substring(0, s.length() - 1))));
                            break;
                        }
                        case 'H':
                        case 'h': {
                            ticks = ticks.add(Ticks.HOUR.x(Long.parseLong(s.substring(0, s.length() - 1))));
                            break;
                        }
                        case 'D':
                        case 'd': {
                            ticks = ticks.add(Ticks.DAY.x(Long.parseLong(s.substring(0, s.length() - 1))));
                            break;
                        }
                        case 'W':
                        case 'w': {
                            ticks = ticks.add(Ticks.WEEK.x(Long.parseLong(s.substring(0, s.length() - 1))));
                            break;
                        }
                        default: {
                            ticks = ticks.add(Long.parseLong(s));
                            break;
                        }
                    }
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
        return ticks;
    }
    
    private Ticks(final long t) {
        this.ticks = t;
    }
    
    public long ticks() {
        return this.ticks;
    }
    
    public boolean hasTicks() {
        return this.ticks > 0L;
    }
    
    public Ticks x(final long x) {
        return (x == 1L) ? this : get(this.ticks * x);
    }
    
    public Ticks x(final double x) {
        return (x == 1.0) ? this : get((long)(this.ticks * x));
    }
    
    public Ticks add(final long t) {
        return (t == 0L) ? this : get(this.ticks + t);
    }
    
    public Ticks add(final Ticks t) {
        return this.add(t.ticks);
    }
    
    public long millis() {
        return this.ticks * Ticks.TICK_MS;
    }
    
    public long seconds() {
        return this.ticks / Ticks.SECOND.ticks;
    }
    
    public double secondsd() {
        return this.ticks / (double)Ticks.SECOND.ticks;
    }
    
    public long minutes() {
        return this.ticks / Ticks.MINUTE.ticks;
    }
    
    public double minutesd() {
        return this.ticks / (double)Ticks.MINUTE.ticks;
    }
    
    public long hours() {
        return this.ticks / Ticks.HOUR.ticks;
    }
    
    public double hoursd() {
        return this.ticks / (double)Ticks.HOUR.ticks;
    }
    
    public long days() {
        return this.ticks / Ticks.DAY.ticks;
    }
    
    public double daysd() {
        return this.ticks / (double)Ticks.DAY.ticks;
    }
    
    public long weeks() {
        return this.ticks / Ticks.WEEK.ticks;
    }
    
    public double weeksd() {
        return this.ticks / (double)Ticks.WEEK.ticks;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof Ticks && this.equalsTimer((Ticks)o));
    }
    
    public boolean equalsTimer(final Ticks t) {
        return this.ticks == t.ticks;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(this.ticks);
    }
    
    @Override
    public String toString() {
        if (this.ticks <= 0L) {
            return "0s";
        }
        final StringBuilder builder = new StringBuilder();
        if (this.ticks < 20L) {
            builder.append(this.ticks);
            builder.append('t');
            return builder.toString();
        }
        final long weeks = this.weeks();
        final boolean hasWeeks = weeks > 0L;
        if (hasWeeks) {
            builder.append(weeks);
            builder.append('w');
        }
        final long days = this.days() % 7L;
        final boolean hasDays = hasWeeks || days != 0L;
        if (days != 0L) {
            if (hasWeeks) {
                builder.append(' ');
            }
            builder.append(days);
            builder.append('d');
        }
        final long hours = this.hours() % 24L;
        final boolean hasHours = hasDays || hours != 0L;
        if (hours != 0L) {
            if (hasDays) {
                builder.append(' ');
            }
            builder.append(hours);
            builder.append('h');
        }
        final long minutes = this.minutes() % 60L;
        final boolean hasMinutes = hasHours || minutes != 0L;
        if (minutes != 0L) {
            if (hasHours) {
                builder.append(' ');
            }
            builder.append(minutes);
            builder.append('m');
        }
        final long seconds = this.seconds() % 60L;
        final boolean hasSeconds = hasMinutes || seconds != 0L;
        if (seconds != 0L) {
            if (hasMinutes) {
                builder.append(' ');
            }
            builder.append(seconds);
            builder.append('s');
        }
        final long t = this.ticks % 20L;
        if (t != 0L) {
            if (hasSeconds) {
                builder.append(' ');
            }
            builder.append(t);
            builder.append('t');
        }
        return builder.toString();
    }
    
    public String toTimeString() {
        return StringUtils.getTimeString(this.millis());
    }
    
    static {
        NO_TICKS = new Ticks(0L);
        ONE_TICK = new Ticks(1L);
        SECOND = Ticks.ONE_TICK.x(20L);
        TICK_MS = 1000L / Ticks.SECOND.ticks();
        MINUTE = Ticks.SECOND.x(60L);
        HOUR = Ticks.MINUTE.x(60L);
        DAY = Ticks.HOUR.x(24L);
        WEEK = Ticks.DAY.x(7L);
    }
}
