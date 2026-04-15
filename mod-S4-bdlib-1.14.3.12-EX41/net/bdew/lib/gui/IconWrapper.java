// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.bdew.lib.Client$;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u000113A!\u0001\u0002\u0001\u0017\tY\u0011jY8o/J\f\u0007\u000f]3s\u0015\t\u0019A!A\u0002hk&T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011c\u0001\u0001\r%A\u0011Q\u0002E\u0007\u0002\u001d)\tq\"A\u0003tG\u0006d\u0017-\u0003\u0002\u0012\u001d\t1\u0011I\\=SK\u001a\u0004\"a\u0005\u000b\u000e\u0003\tI!!\u0006\u0002\u0003\u000fQ+\u0007\u0010^;sK\"Aq\u0003\u0001BC\u0002\u0013\u0005\u0001$\u0001\u0005sKN|WO]2f+\u0005I\u0002C\u0001\u000e \u001b\u0005Y\"B\u0001\u000f\u001e\u0003\u0011)H/\u001b7\u000b\u0005yA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u00013D\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\"A!\u0005\u0001B\u0001B\u0003%\u0011$A\u0005sKN|WO]2fA!AA\u0005\u0001B\u0001B\u0003%Q%A\u0003b\u0013\u000e|g\u000e\u0005\u0002'[5\tqE\u0003\u0002)S\u00059A/\u001a=ukJ,'B\u0001\u0016,\u0003!\u0011XM\u001c3fe\u0016\u0014(B\u0001\u0017\u001e\u0003\u0019\u0019G.[3oi&\u0011af\n\u0002\u0013)\u0016DH/\u001e:f\u0003Rd\u0017m]*qe&$X\rC\u00031\u0001\u0011\u0005\u0011'\u0001\u0004=S:LGO\u0010\u000b\u0004eM\"\u0004CA\n\u0001\u0011\u00159r\u00061\u0001\u001a\u0011\u0015!s\u00061\u0001&\u0011\u001d1\u0004A1A\u0005\u0002]\nA![2p]V\tQ\u0005\u0003\u0004:\u0001\u0001\u0006I!J\u0001\u0006S\u000e|g\u000e\t\u0005\u0006w\u0001!\t\u0001P\u0001\u0003kF*\u0012!\u0010\t\u0003\u001byJ!a\u0010\b\u0003\u000b\u0019cw.\u0019;\t\u000b\u0005\u0003A\u0011\u0001\u001f\u0002\u0005U\u0014\u0004\"B\"\u0001\t\u0003a\u0014A\u0001<2\u0011\u0015)\u0005\u0001\"\u0001=\u0003\t1(\u0007C\u0003H\u0001\u0011\u0005\u0001*\u0001\u0003cS:$G#A%\u0011\u00055Q\u0015BA&\u000f\u0005\u0011)f.\u001b;")
public class IconWrapper implements Texture
{
    private final ResourceLocation resource;
    private final TextureAtlasSprite icon;
    
    public ResourceLocation resource() {
        return this.resource;
    }
    
    public TextureAtlasSprite icon() {
        return this.icon;
    }
    
    @Override
    public float u1() {
        return this.icon().func_94209_e();
    }
    
    @Override
    public float u2() {
        return this.icon().func_94212_f();
    }
    
    @Override
    public float v1() {
        return this.icon().func_94206_g();
    }
    
    @Override
    public float v2() {
        return this.icon().func_94210_h();
    }
    
    @Override
    public void bind() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.resource());
    }
    
    public IconWrapper(final ResourceLocation resource, final TextureAtlasSprite aIcon) {
        this.resource = resource;
        this.icon = ((aIcon == null) ? Client$.MODULE$.missingIcon() : aIcon);
    }
}
