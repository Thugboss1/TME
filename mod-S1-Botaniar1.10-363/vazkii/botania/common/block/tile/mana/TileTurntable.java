// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileTurntable extends TileMod implements ITickable
{
    private static final String TAG_SPEED = "speed";
    private static final String TAG_BACKWARDS = "backwards";
    int speed;
    boolean backwards;
    
    public TileTurntable() {
        this.speed = 1;
        this.backwards = false;
    }
    
    public void func_73660_a() {
        boolean redstone = false;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final int redstoneSide = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(dir), dir);
            if (redstoneSide > 0) {
                redstone = true;
            }
        }
        if (!redstone) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177984_a());
            if (tile instanceof TileSpreader) {
                final TileSpreader tileSpreader;
                final TileSpreader spreader = tileSpreader = (TileSpreader)tile;
                tileSpreader.rotationX += this.speed * (this.backwards ? -1 : 1);
                if (spreader.rotationX >= 360.0f) {
                    final TileSpreader tileSpreader2 = spreader;
                    tileSpreader2.rotationX -= 360.0f;
                }
                if (!this.field_145850_b.field_72995_K) {
                    spreader.checkForReceiver();
                }
            }
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("speed", this.speed);
        cmp.func_74757_a("backwards", this.backwards);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.speed = cmp.func_74762_e("speed");
        this.backwards = cmp.func_74767_n("backwards");
    }
    
    public void onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return;
        }
        if (player.func_70093_af()) {
            this.backwards = !this.backwards;
        }
        else {
            this.speed = ((this.speed == 6) ? 1 : (this.speed + 1));
        }
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final int color = -1442814464;
        final char motion = this.backwards ? '<' : '>';
        String speed = TextFormatting.BOLD + "";
        for (int i = 0; i < this.speed; ++i) {
            speed += motion;
        }
        final int x = res.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(speed) / 2;
        final int y = res.func_78328_b() / 2 - 15;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        mc.field_71466_p.func_175063_a(speed, (float)x, (float)y, color);
        GlStateManager.func_179084_k();
    }
}
