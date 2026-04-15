// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import java.io.File;
import java.io.Reader;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u001d;Q!\u0001\u0002\t\u0002-\tQBU3dSB,7\u000fS3ma\u0016\u0014(BA\u0002\u0005\u0003\u001d\u0011XmY5qKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!!\u0004*fG&\u0004Xm\u001d%fYB,'o\u0005\u0002\u000e!A\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t1\u0011I\\=SK\u001aDQaF\u0007\u0005\u0002a\ta\u0001P5oSRtD#A\u0006\t\u000biiA\u0011A\u000e\u0002\u00171|\u0017\rZ\"p]\u001aLwm\u001d\u000b\u00079}A#\u0006\u000e\u001c\u0011\u0005Ei\u0012B\u0001\u0010\u0013\u0005\u0011)f.\u001b;\t\u000b\u0001J\u0002\u0019A\u0011\u0002\u000f5|GMT1nKB\u0011!%\n\b\u0003#\rJ!\u0001\n\n\u0002\rA\u0013X\rZ3g\u0013\t1sE\u0001\u0004TiJLgn\u001a\u0006\u0003IIAQ!K\rA\u0002\u0005\nA\u0002\\5tiJ+7o\\;sG\u0016DQaK\rA\u00021\n\u0011bY8oM&<G)\u001b:\u0011\u00055\u0012T\"\u0001\u0018\u000b\u0005=\u0002\u0014AA5p\u0015\u0005\t\u0014\u0001\u00026bm\u0006L!a\r\u0018\u0003\t\u0019KG.\u001a\u0005\u0006ke\u0001\r!I\u0001\fe\u0016\u001c()Y:f\u001d\u0006lW\rC\u000383\u0001\u0007\u0001(\u0001\u0004m_\u0006$WM\u001d\t\u0003\u0019eJ!A\u000f\u0002\u0003\u0019I+7-\u001b9f\u0019>\fG-\u001a:\t\u000bqjA\u0011A\u001f\u0002\u001bQ\u0014\u0018\u0010T8bI\u000e{gNZ5h)\u0015abhQ#G\u0011\u0015y4\b1\u0001A\u0003\u0019\u0011X-\u00193feB\u0011Q&Q\u0005\u0003\u0005:\u0012aAU3bI\u0016\u0014\b\"\u0002#<\u0001\u0004\t\u0013\u0001\u00029bi\"DQ\u0001I\u001eA\u0002\u0005BQaN\u001eA\u0002a\u0002")
public final class RecipesHelper
{
    public static void tryLoadConfig(final Reader reader, final String path, final String modName, final RecipeLoader loader) {
        RecipesHelper$.MODULE$.tryLoadConfig(reader, path, modName, loader);
    }
    
    public static void loadConfigs(final String modName, final String listResource, final File configDir, final String resBaseName, final RecipeLoader loader) {
        RecipesHelper$.MODULE$.loadConfigs(modName, listResource, configDir, resBaseName, loader);
    }
}
