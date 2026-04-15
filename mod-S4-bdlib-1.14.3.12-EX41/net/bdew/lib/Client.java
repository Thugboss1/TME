// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001)<Q!\u0001\u0002\t\u0002%\taa\u00117jK:$(BA\u0002\u0005\u0003\ra\u0017N\u0019\u0006\u0003\u000b\u0019\tAA\u00193fo*\tq!A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000b\u00175\t!AB\u0003\r\u0005!\u0005QB\u0001\u0004DY&,g\u000e^\n\u0003\u00179\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\f\t\u00031\u0012A\u0002\u001fj]&$h\bF\u0001\n\u0011\u0015A2\u0002\"\u0001\u001a\u0003%i\u0017N\\3de\u00064G/F\u0001\u001b!\tYr$D\u0001\u001d\u0015\tib$\u0001\u0004dY&,g\u000e\u001e\u0006\u00031\u0019I!\u0001\t\u000f\u0003\u00135Kg.Z2sC\u001a$\b\"\u0002\u0012\f\t\u0003\u0019\u0013\u0001\u00044p]R\u0014VM\u001c3fe\u0016\u0014X#\u0001\u0013\u0011\u0005\u0015BS\"\u0001\u0014\u000b\u0005\u001db\u0012aA4vS&\u0011\u0011F\n\u0002\r\r>tGOU3oI\u0016\u0014XM\u001d\u0005\u0006W-!\t\u0001L\u0001\re\u0016tG-\u001a:F]\u001eLg.Z\u000b\u0002[A\u0011afM\u0007\u0002_)\u0011\u0001'M\u0001\bi\u0016DH/\u001e:f\u0015\t\u0011D$\u0001\u0005sK:$WM]3s\u0013\t!tF\u0001\bUKb$XO]3NC:\fw-\u001a:\t\u000bYZA\u0011A\u001c\u0002\u000b]|'\u000f\u001c3\u0016\u0003a\u0002\"!\u000f\u001f\u000e\u0003iR!a\u000f\u000f\u0002\u00175,H\u000e^5qY\u0006LXM]\u0005\u0003{i\u00121bV8sY\u0012\u001cE.[3oi\")qh\u0003C\u0001\u0001\u00061\u0001\u000f\\1zKJ,\u0012!\u0011\t\u0003\u0005\u0016k\u0011a\u0011\u0006\u0003\tr\ta!\u001a8uSRL\u0018B\u0001$D\u00059)e\u000e^5usBc\u0017-_3s'BCQ\u0001S\u0006\u0005\u00021\na\u0002^3yiV\u0014X-T1oC\u001e,'\u000fC\u0003K\u0017\u0011\u00051*\u0001\tuKb$XO]3NCB\u0014En\\2lgV\tA\n\u0005\u0002/\u001b&\u0011aj\f\u0002\u000b)\u0016DH/\u001e:f\u001b\u0006\u0004\b\"\u0002)\f\t\u0003\t\u0016a\u00032m_\u000e\\7i\u001c7peN,\u0012A\u0015\t\u0003'Zk\u0011\u0001\u0016\u0006\u0003+F\nQaY8m_JL!a\u0016+\u0003\u0017\tcwnY6D_2|'o\u001d\u0005\u00063.!\tAW\u0001\u000bSR,WnQ8m_J\u001cX#A.\u0011\u0005Mc\u0016BA/U\u0005)IE/Z7D_2|'o\u001d\u0005\u0006?.!\t\u0001Y\u0001\f[&\u001c8/\u001b8h\u0013\u000e|g.F\u0001b!\tq#-\u0003\u0002d_\t\u0011B+\u001a=ukJ,\u0017\t\u001e7bgN\u0003(/\u001b;f\u0011\u0015)7\u0002\"\u0001g\u0003%\u0019\b.\u001b4u\t><h.F\u0001h!\ty\u0001.\u0003\u0002j!\t9!i\\8mK\u0006t\u0007")
public final class Client
{
    public static boolean shiftDown() {
        return Client$.MODULE$.shiftDown();
    }
    
    public static TextureAtlasSprite missingIcon() {
        return Client$.MODULE$.missingIcon();
    }
    
    public static ItemColors itemColors() {
        return Client$.MODULE$.itemColors();
    }
    
    public static BlockColors blockColors() {
        return Client$.MODULE$.blockColors();
    }
    
    public static TextureMap textureMapBlocks() {
        return Client$.MODULE$.textureMapBlocks();
    }
    
    public static TextureManager textureManager() {
        return Client$.MODULE$.textureManager();
    }
    
    public static EntityPlayerSP player() {
        return Client$.MODULE$.player();
    }
    
    public static WorldClient world() {
        return Client$.MODULE$.world();
    }
    
    public static TextureManager renderEngine() {
        return Client$.MODULE$.renderEngine();
    }
    
    public static FontRenderer fontRenderer() {
        return Client$.MODULE$.fontRenderer();
    }
    
    public static Minecraft minecraft() {
        return Client$.MODULE$.minecraft();
    }
}
