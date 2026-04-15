// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import appeng.core.AppEng;
import appeng.util.Platform;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ITickable;
import appeng.tile.AEBaseTile;

public class TileCubeGenerator extends AEBaseTile implements ITickable
{
    private int size;
    private ItemStack is;
    private int countdown;
    private EntityPlayer who;
    
    public TileCubeGenerator() {
        this.size = 3;
        this.is = ItemStack.field_190927_a;
        this.countdown = 200;
        this.who = null;
    }
    
    public void func_73660_a() {
        if (!this.is.func_190926_b() && Platform.isServer()) {
            --this.countdown;
            if (this.countdown % 20 == 0) {
                for (final EntityPlayer e : AppEng.proxy.getPlayers()) {
                    e.func_145747_a((ITextComponent)new TextComponentString("Spawning in... " + this.countdown / 20));
                }
            }
            if (this.countdown <= 0) {
                this.spawn();
            }
        }
    }
    
    private void spawn() {
        this.field_145850_b.func_175698_g(this.field_174879_c);
        final Item i = this.is.func_77973_b();
        final EnumFacing side = EnumFacing.UP;
        final int half = (int)Math.floor(this.size / 2);
        for (int y = 0; y < this.size; ++y) {
            for (int x = -half; x < half; ++x) {
                for (int z = -half; z < half; ++z) {
                    final BlockPos p = this.field_174879_c.func_177982_a(x, y - 1, z);
                    i.func_180614_a(this.who, this.field_145850_b, p, EnumHand.MAIN_HAND, side, 0.5f, 0.0f, 0.5f);
                }
            }
        }
    }
    
    void click(final EntityPlayer player) {
        if (Platform.isServer()) {
            final ItemStack hand = player.field_71071_by.func_70448_g();
            this.who = player;
            if (hand.func_190926_b()) {
                this.is = ItemStack.field_190927_a;
                if (player.func_70093_af()) {
                    --this.size;
                }
                else {
                    ++this.size;
                }
                if (this.size < 3) {
                    this.size = 3;
                }
                if (this.size > 64) {
                    this.size = 64;
                }
                player.func_145747_a((ITextComponent)new TextComponentString("Size: " + this.size));
            }
            else {
                this.countdown = 200;
                this.is = hand;
            }
        }
    }
}
