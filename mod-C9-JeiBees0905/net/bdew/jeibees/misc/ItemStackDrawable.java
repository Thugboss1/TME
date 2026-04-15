// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;
import mezz.jei.api.gui.IDrawable;

@ScalaSignature(bytes = "\u0006\u000193A!\u0001\u0002\u0001\u0017\t\t\u0012\n^3n'R\f7m\u001b#sC^\f'\r\\3\u000b\u0005\r!\u0011\u0001B7jg\u000eT!!\u0002\u0004\u0002\u000f),\u0017NY3fg*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001A\u0002\u0006\t\u0003\u001bIi\u0011A\u0004\u0006\u0003\u001fA\tA\u0001\\1oO*\t\u0011#\u0001\u0003kCZ\f\u0017BA\n\u000f\u0005\u0019y%M[3diB\u0011QCH\u0007\u0002-)\u0011q\u0003G\u0001\u0004OVL'BA\r\u001b\u0003\r\t\u0007/\u001b\u0006\u00037q\t1A[3j\u0015\u0005i\u0012\u0001B7fujL!a\b\f\u0003\u0013%#%/Y<bE2,\u0007\u0002C\u0011\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0012\u0002\t%$X-\u001c\t\u0003G\u001dj\u0011\u0001\n\u0006\u0003C\u0015R!A\n\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u0015%\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003+\u0001\u0011\u00051&\u0001\u0004=S:LGO\u0010\u000b\u0003Y9\u0002\"!\f\u0001\u000e\u0003\tAQ!I\u0015A\u0002\tBQ\u0001\r\u0001\u0005BE\n\u0001bZ3u/&$G\u000f\u001b\u000b\u0002eA\u00111GN\u0007\u0002i)\tQ'A\u0003tG\u0006d\u0017-\u0003\u00028i\t\u0019\u0011J\u001c;\t\u000be\u0002A\u0011I\u0019\u0002\u0013\u001d,G\u000fS3jO\"$\b\"B\u001e\u0001\t\u0003b\u0014\u0001\u00023sC^$\"!\u0010!\u0011\u0005Mr\u0014BA 5\u0005\u0011)f.\u001b;\t\u000b\u0019R\u0004\u0019A!\u0011\u0005\t+U\"A\"\u000b\u0005\u0011+\u0013AB2mS\u0016tG/\u0003\u0002G\u0007\nIQ*\u001b8fGJ\fg\r\u001e\u0005\u0006w\u0001!\t\u0005\u0013\u000b\u0005{%SE\nC\u0003'\u000f\u0002\u0007\u0011\tC\u0003L\u000f\u0002\u0007!'A\u0004y\u001f\u001a47/\u001a;\t\u000b5;\u0005\u0019\u0001\u001a\u0002\u000fe|eMZ:fi\u0002")
public class ItemStackDrawable implements IDrawable
{
    private final ItemStack item;
    
    public int getWidth() {
        return 16;
    }
    
    public int getHeight() {
        return 16;
    }
    
    public void draw(final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        GlStateManager.func_179126_j();
        RenderHelper.func_74520_c();
        minecraft.func_175599_af().func_184391_a((EntityLivingBase)null, this.item, xOffset, yOffset);
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
    }
    
    public ItemStackDrawable(final ItemStack item) {
        this.item = item;
    }
}
