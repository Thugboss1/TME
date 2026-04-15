// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.proxy.ClientProxy;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class ElementDemonAura extends HUDElement
{
    private static final ResourceLocation BAR_LOCATION;
    private final List<EnumDemonWillType> orderedTypes;
    
    public ElementDemonAura() {
        super(80, 46);
        this.orderedTypes = Lists.newArrayList((Object[])new EnumDemonWillType[] { EnumDemonWillType.DEFAULT, EnumDemonWillType.CORROSIVE, EnumDemonWillType.STEADFAST, EnumDemonWillType.DESTRUCTIVE, EnumDemonWillType.VENGEFUL });
    }
    
    @Override
    public void draw(final ScaledResolution resolution, final float partialTicks, final int drawX, final int drawY) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
        minecraft.func_110434_K().func_110577_a(ElementDemonAura.BAR_LOCATION);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        this.drawTexturedModalRect(drawX, drawY, 0.0, 210.0, 80.0, 46.0);
        final double maxAmount = Utils.getDemonWillResolution(player);
        int i = 0;
        for (final EnumDemonWillType type : this.orderedTypes) {
            ++i;
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            minecraft.func_110434_K().func_110577_a(ElementDemonAura.BAR_LOCATION);
            final int textureXOffset = (i > 3) ? (i - 3) : (3 - i);
            final int maxBarSize = 30 - 2 * textureXOffset;
            final double amount = (ClientProxy.currentAura == null) ? 0.0 : ClientProxy.currentAura.getWill(type);
            final double ratio = Math.max(Math.min(amount / maxAmount, 1.0), 0.0);
            final double width = maxBarSize * ratio * 2.0;
            final double height = 2.0;
            final double x = drawX + 2 * textureXOffset + 10;
            final double y = drawY + 4 * i + 10;
            final double textureX = 2 * textureXOffset + 84;
            final double textureY = 4 * i + 220;
            this.drawTexturedModalRect(x, y, textureX, textureY, width, height);
            if (player.func_70093_af()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(x - 2 * textureXOffset + 70.0, y - 1.0, 0.0);
                GlStateManager.func_179139_a(0.5, 0.5, 1.0);
                minecraft.field_71466_p.func_175063_a(String.valueOf((int)amount), 0.0f, 2.0f, 16777215);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    @Override
    public boolean shouldRender(final Minecraft minecraft) {
        return Utils.canPlayerSeeDemonWill((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
    }
    
    static {
        BAR_LOCATION = new ResourceLocation("bloodmagic", "textures/hud/bars.png");
    }
}
