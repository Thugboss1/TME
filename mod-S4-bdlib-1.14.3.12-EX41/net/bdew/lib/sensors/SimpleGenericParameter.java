// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import net.bdew.lib.gui.Color$;
import net.bdew.lib.gui.Color;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Texture;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M3Q!\u0001\u0002\u0002\u0002-\u0011acU5na2,w)\u001a8fe&\u001c\u0007+\u0019:b[\u0016$XM\u001d\u0006\u0003\u0007\u0011\tqa]3og>\u00148O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\b\u000e\u0003\tI!a\u0004\u0002\u0003-\u001d+g.\u001a:jGN+gn]8s!\u0006\u0014\u0018-\\3uKJD\u0001\"\u0005\u0001\u0003\u0002\u0003\u0006IAE\u0001\u0007gf\u001cH/Z71\u0007MAR\u0005\u0005\u0003\u000e)Y!\u0013BA\u000b\u0003\u00051\u0019VM\\:peNK8\u000f^3n!\t9\u0002\u0004\u0004\u0001\u0005\u0013e\u0001\u0012\u0011!A\u0001\u0006\u0003Q\"aA0%cE\u00111$\t\t\u00039}i\u0011!\b\u0006\u0002=\u0005)1oY1mC&\u0011\u0001%\b\u0002\b\u001d>$\b.\u001b8h!\ta\"%\u0003\u0002$;\t\u0019\u0011I\\=\u0011\u0005])C!\u0003\u0014\u0011\u0003\u0003\u0005\tQ!\u0001\u001b\u0005\ryFE\r\u0005\u0006Q\u0001!\t!K\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005)Z\u0003CA\u0007\u0001\u0011\u0015\tr\u00051\u0001-a\ris&\r\t\u0005\u001bQq\u0003\u0007\u0005\u0002\u0018_\u0011I\u0011dKA\u0001\u0002\u0003\u0015\tA\u0007\t\u0003/E\"\u0011BJ\u0016\u0002\u0002\u0003\u0005)\u0011\u0001\u000e\t\u000bM\u0002a\u0011\u0001\u001b\u0002\u000fQ,\u0007\u0010^;sKV\tQ\u0007\u0005\u00027s5\tqG\u0003\u00029\t\u0005\u0019q-^5\n\u0005i:$a\u0002+fqR,(/\u001a\u0015\u0005eq2u\t\u0005\u0002>\t6\taH\u0003\u0002@\u0001\u0006Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\u0005\u0005\u0013\u0015a\u00014nY*\u00111\tC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\t)eH\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\u0005A\u0015BA%K\u0003\u0019\u0019E*S#O)*\u00111JP\u0001\u0005'&$W\rC\u0003N\u0001\u0011\u0005a*\u0001\u0007uKb$XO]3D_2|'/F\u0001P!\t1\u0004+\u0003\u0002Ro\t)1i\u001c7pe\"\"A\n\u0010$H\u0001")
public abstract class SimpleGenericParameter extends GenericSensorParameter
{
    @SideOnly(Side.CLIENT)
    public abstract Texture texture();
    
    @SideOnly(Side.CLIENT)
    public Color textureColor() {
        return Color$.MODULE$.white();
    }
    
    public SimpleGenericParameter(final SensorSystem<?, ?> system) {
        super(system);
    }
}
