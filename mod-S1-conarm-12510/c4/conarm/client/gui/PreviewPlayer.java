// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import c4.conarm.lib.utils.ConstructUtils;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.stats.StatBase;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.entity.AbstractClientPlayer;

public class PreviewPlayer extends AbstractClientPlayer
{
    private static final GameProfile previewProfile;
    private final AbstractClientPlayer player;
    
    public PreviewPlayer(final World world, final AbstractClientPlayer player) {
        super(world, PreviewPlayer.previewProfile);
        this.player = player;
        this.func_184212_Q().func_187227_b(PreviewPlayer.field_184827_bp, player.func_184212_Q().func_187225_a(PreviewPlayer.field_184827_bp));
    }
    
    @Nonnull
    public Vec3d func_174791_d() {
        return new Vec3d(0.0, 0.0, 0.0);
    }
    
    public ITextComponent func_145748_c_() {
        return this.player.func_145748_c_();
    }
    
    public boolean func_70003_b(final int i, final String s) {
        return false;
    }
    
    public void func_146105_b(final ITextComponent chatComponent, final boolean actionBar) {
    }
    
    public void func_145747_a(final ITextComponent component) {
    }
    
    public void func_71064_a(final StatBase par1StatBase, final int par2) {
    }
    
    public void openGui(@Nonnull final Object mod, final int modGuiId, @Nonnull final World world, final int x, final int y, final int z) {
    }
    
    public boolean func_180431_b(@Nonnull final DamageSource source) {
        return true;
    }
    
    public boolean func_96122_a(final EntityPlayer player) {
        return false;
    }
    
    public void func_70645_a(@Nonnull final DamageSource source) {
    }
    
    public Entity changeDimension(final int dim, @Nonnull final ITeleporter teleporter) {
        return (Entity)this;
    }
    
    @Nullable
    protected NetworkPlayerInfo func_175155_b() {
        final NetHandlerPlayClient client = Minecraft.func_71410_x().func_147114_u();
        NetworkPlayerInfo info = null;
        if (client != null) {
            info = client.func_175102_a(this.player.func_110124_au());
        }
        return info;
    }
    
    static {
        previewProfile = new GameProfile(UUID.fromString("79240efc-40f7-45a5-b8f9-4dc3e5cfc34a"), ConstructUtils.getPrefixedName("armor_preview"));
    }
}
