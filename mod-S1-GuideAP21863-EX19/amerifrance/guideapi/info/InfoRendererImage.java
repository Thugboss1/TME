// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.info;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.IInfoRenderer;

public class InfoRendererImage implements IInfoRenderer
{
    private final ResourceLocation image;
    private final int imageX;
    private final int imageY;
    private final int imageWidth;
    private final int imageHeight;
    
    public InfoRendererImage(final ResourceLocation image, final int imageX, final int imageY, final int imageWidth, final int imageHeight) {
        this.image = image;
        this.imageX = imageX;
        this.imageY = imageY;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
    }
    
    @Override
    public void drawInformation(final Book book, final World world, final BlockPos pos, final IBlockState state, final RayTraceResult rayTrace, final EntityPlayer player) {
        final ScaledResolution resolution = new ScaledResolution(Minecraft.func_71410_x());
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.image);
        Gui.func_146110_a(resolution.func_78326_a() / 2 + 20, resolution.func_78328_b() / 2 - this.imageHeight / 2, (float)this.imageX, (float)this.imageY, this.imageWidth, this.imageHeight, (float)this.imageWidth, (float)this.imageHeight);
    }
}
