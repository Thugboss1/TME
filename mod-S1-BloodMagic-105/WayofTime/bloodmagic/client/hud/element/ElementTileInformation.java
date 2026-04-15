// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import java.util.function.Consumer;
import com.google.common.collect.Lists;
import java.util.function.Function;
import WayofTime.bloodmagic.client.Sprite;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.tileentity.TileEntity;

public abstract class ElementTileInformation<T extends TileEntity> extends HUDElement
{
    protected final Class<T> tileClass;
    private final List<Pair<Sprite, Function<T, String>>> information;
    
    public ElementTileInformation(final int width, final int lines, final Class<T> tileClass) {
        super(width, 18 * lines - 2);
        this.tileClass = tileClass;
        this.information = Lists.newArrayList();
        this.gatherInformation(this.information::add);
    }
    
    public abstract void gatherInformation(final Consumer<Pair<Sprite, Function<T, String>>> p0);
    
    @Override
    public void draw(final ScaledResolution resolution, final float partialTicks, final int drawX, final int drawY) {
        final T tile = (T)Minecraft.func_71410_x().field_71441_e.func_175625_s(Minecraft.func_71410_x().field_71476_x.func_178782_a());
        int yOffset = 0;
        for (final Pair<Sprite, Function<T, String>> sprite : this.information) {
            ((Sprite)sprite.getLeft()).draw(drawX, drawY + yOffset);
            final int textY = drawY + yOffset + ((Sprite)sprite.getLeft()).getTextureHeight() / 4;
            Minecraft.func_71410_x().field_71466_p.func_175063_a((tile != null && tile.getClass() == this.tileClass) ? ((Function)sprite.getRight()).apply(tile) : "?", (float)(drawX + ((Sprite)sprite.getLeft()).getTextureWidth() + 2), (float)textY, Color.WHITE.getRGB());
            yOffset += ((Sprite)sprite.getLeft()).getTextureHeight() + 2;
        }
    }
    
    @Override
    public boolean shouldRender(final Minecraft minecraft) {
        final RayTraceResult trace = Minecraft.func_71410_x().field_71476_x;
        if (trace == null || trace.field_72313_a != RayTraceResult.Type.BLOCK) {
            return false;
        }
        final TileEntity tile = Minecraft.func_71410_x().field_71441_e.func_175625_s(trace.func_178782_a());
        return tile != null && this.tileClass.isAssignableFrom(tile.getClass());
    }
}
