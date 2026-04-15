// 
// Decompiled by Procyon v0.6.0
// 

package com.n247s.api.eventapi.eventsystem;

import com.n247s.api.eventapi.EventApi;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface CustomEventSubscribe {
    Priority eventPriority() default Priority.Normal;
    
    public enum Priority
    {
        Highest, 
        High, 
        Normal, 
        Low, 
        Lowest;
        
        public static Priority getPriorityInOrder(final int i) {
            switch (i) {
                case 0: {
                    return Priority.Highest;
                }
                case 1: {
                    return Priority.High;
                }
                case 2: {
                    return Priority.Normal;
                }
                case 3: {
                    return Priority.Low;
                }
                case 4: {
                    return Priority.Lowest;
                }
                default: {
                    EventApi.logger.catching((Throwable)new IllegalArgumentException("Priority Number Can't be lower than 0, or higher than 4!"));
                    return null;
                }
            }
        }
    }
}
