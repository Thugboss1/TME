// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import java.util.function.Function;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface RitualRegister {
    String value();
    
    Class<? extends Function<Class<? extends Ritual>, Ritual>> factory() default DefaultRitualFactory.class;
    
    public static class DefaultRitualFactory implements Function<Class<? extends Ritual>, Ritual>
    {
        @Override
        public Ritual apply(final Class<? extends Ritual> aClass) {
            try {
                return (Ritual)aClass.newInstance();
            }
            catch (final Exception e) {
                return null;
            }
        }
    }
    
    public static class DefaultImperfectRitualFactory implements Function<Class<? extends ImperfectRitual>, ImperfectRitual>
    {
        @Override
        public ImperfectRitual apply(final Class<? extends ImperfectRitual> aClass) {
            try {
                return (ImperfectRitual)aClass.newInstance();
            }
            catch (final Exception e) {
                return null;
            }
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.TYPE })
    public @interface Imperfect {
        String value();
        
        Class<? extends Function<Class<? extends ImperfectRitual>, ImperfectRitual>> factory() default DefaultImperfectRitualFactory.class;
    }
}
