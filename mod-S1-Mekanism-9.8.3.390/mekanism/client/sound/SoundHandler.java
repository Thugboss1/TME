// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.sound;

import net.minecraft.client.audio.Sound;
import javax.annotation.Nullable;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeTile;
import net.minecraftforge.client.ForgeHooksClient;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.audio.ITickableSound;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.client.audio.ISound;
import java.util.Map;
import java.util.UUID;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class SoundHandler
{
    private static Set<UUID> jetpackSounds;
    private static Set<UUID> gasmaskSounds;
    private static Set<UUID> flamethrowerSounds;
    private static Map<Long, ISound> soundMap;
    private static boolean IN_MUFFLED_CHECK;
    
    public static void clearPlayerSounds() {
        SoundHandler.jetpackSounds.clear();
        SoundHandler.gasmaskSounds.clear();
        SoundHandler.flamethrowerSounds.clear();
    }
    
    public static void clearPlayerSounds(final UUID uuid) {
        SoundHandler.jetpackSounds.remove(uuid);
        SoundHandler.gasmaskSounds.remove(uuid);
        SoundHandler.flamethrowerSounds.remove(uuid);
    }
    
    public static void startSound(@Nonnull final World world, @Nonnull final UUID uuid, @Nonnull final PlayerSound.SoundType soundType) {
        switch (soundType) {
            case JETPACK: {
                if (!SoundHandler.jetpackSounds.contains(uuid)) {
                    final EntityPlayer player = world.func_152378_a(uuid);
                    if (player != null) {
                        SoundHandler.jetpackSounds.add(uuid);
                        playSound((ISound)new JetpackSound(player));
                    }
                    break;
                }
                break;
            }
            case GAS_MASK: {
                if (!SoundHandler.gasmaskSounds.contains(uuid)) {
                    final EntityPlayer player = world.func_152378_a(uuid);
                    if (player != null) {
                        SoundHandler.gasmaskSounds.add(uuid);
                        playSound((ISound)new GasMaskSound(player));
                    }
                    break;
                }
                break;
            }
            case FLAMETHROWER: {
                if (SoundHandler.flamethrowerSounds.contains(uuid)) {
                    break;
                }
                final EntityPlayer player = world.func_152378_a(uuid);
                if (player != null) {
                    SoundHandler.flamethrowerSounds.add(uuid);
                    playSound((ISound)new FlamethrowerSound.Active(player));
                    playSound((ISound)new FlamethrowerSound.Idle(player));
                    break;
                }
                break;
            }
        }
    }
    
    public static void playSound(final SoundEvent sound) {
        playSound((ISound)PositionedSoundRecord.func_194007_a(sound, 1.0f, (float)MekanismConfig.current().client.baseSoundVolume.val()));
    }
    
    public static void playSound(final ISound sound) {
        Minecraft.func_71410_x().func_147118_V().func_147682_a(sound);
    }
    
    public static ISound startTileSound(final ResourceLocation soundLoc, final float volume, final BlockPos pos) {
        ISound s = SoundHandler.soundMap.get(pos.func_177986_g());
        if (s == null || !Minecraft.func_71410_x().func_147118_V().func_147692_c(s)) {
            s = (ISound)new PositionedSoundRecord(soundLoc, SoundCategory.BLOCKS, (float)(volume * MekanismConfig.current().client.baseSoundVolume.val()), 1.0f, true, 0, ISound.AttenuationType.LINEAR, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f) {
                public float func_147653_e() {
                    if (this.field_184367_a == null) {
                        this.func_184366_a(Minecraft.func_71410_x().func_147118_V());
                    }
                    return super.func_147653_e();
                }
            };
            playSound(s);
            s = SoundHandler.soundMap.get(pos.func_177986_g());
        }
        return s;
    }
    
    public static void stopTileSound(final BlockPos pos) {
        final long posKey = pos.func_177986_g();
        final ISound s = SoundHandler.soundMap.get(posKey);
        if (s != null) {
            Minecraft.func_71410_x().func_147118_V().func_147683_b(s);
            SoundHandler.soundMap.remove(posKey);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTilePlaySound(final PlaySoundEvent event) {
        ISound resultSound = event.getResultSound();
        if (resultSound == null || SoundHandler.IN_MUFFLED_CHECK) {
            return;
        }
        final ResourceLocation soundLoc = event.getSound().func_147650_b();
        if (!soundLoc.func_110624_b().equals("mekanism")) {
            return;
        }
        if (event.getName().startsWith("etc.")) {
            return;
        }
        if (event.getSound() instanceof PlayerSound) {
            event.setResultSound(event.getSound());
            return;
        }
        resultSound = (ISound)new TileSound(event.getSound(), resultSound.func_147653_e());
        event.setResultSound(resultSound);
        final BlockPos pos = new BlockPos((double)(resultSound.func_147649_g() - 0.5f), (double)(resultSound.func_147654_h() - 0.5f), resultSound.func_147651_i() - 0.5);
        SoundHandler.soundMap.put(pos.func_177986_g(), resultSound);
    }
    
    static {
        SoundHandler.jetpackSounds = new HashSet<UUID>();
        SoundHandler.gasmaskSounds = new HashSet<UUID>();
        SoundHandler.flamethrowerSounds = new HashSet<UUID>();
        SoundHandler.soundMap = new HashMap<Long, ISound>();
        SoundHandler.IN_MUFFLED_CHECK = false;
    }
    
    private static class TileSound implements ITickableSound
    {
        private ISound original;
        private float volume;
        private boolean donePlaying;
        private int checkInterval;
        private Minecraft mc;
        
        TileSound(final ISound original, final float volume) {
            this.donePlaying = false;
            this.checkInterval = 60 + ThreadLocalRandom.current().nextInt(20);
            this.mc = Minecraft.func_71410_x();
            this.original = original;
            this.volume = volume * this.getMufflingFactor();
        }
        
        public void func_73660_a() {
            if (this.mc.field_71441_e.func_82737_E() % this.checkInterval == 0L) {
                SoundHandler.IN_MUFFLED_CHECK = true;
                final ISound s = ForgeHooksClient.playSound(this.mc.func_147118_V().field_147694_f, this.original);
                SoundHandler.IN_MUFFLED_CHECK = false;
                if (s == this) {
                    this.volume = this.original.func_147653_e() * this.getMufflingFactor();
                }
                else if (s == null) {
                    this.donePlaying = true;
                }
                else {
                    this.volume = s.func_147653_e() * this.getMufflingFactor();
                }
            }
        }
        
        private float getMufflingFactor() {
            final TileEntity te = this.mc.field_71441_e.func_175625_s(new BlockPos((double)this.original.func_147649_g(), (double)this.original.func_147654_h(), (double)this.original.func_147651_i()));
            if (te instanceof IUpgradeTile && ((IUpgradeTile)te).getComponent().supports(Upgrade.MUFFLING)) {
                final int mufflerCount = ((IUpgradeTile)te).getComponent().getUpgrades(Upgrade.MUFFLING);
                return 1.0f - mufflerCount / (float)Upgrade.MUFFLING.getMax();
            }
            return 1.0f;
        }
        
        public boolean func_147667_k() {
            return this.donePlaying;
        }
        
        public float func_147653_e() {
            return this.volume;
        }
        
        @Nonnull
        public ResourceLocation func_147650_b() {
            return this.original.func_147650_b();
        }
        
        @Nullable
        public SoundEventAccessor func_184366_a(@Nonnull final net.minecraft.client.audio.SoundHandler handler) {
            return this.original.func_184366_a(handler);
        }
        
        @Nonnull
        public Sound func_184364_b() {
            return this.original.func_184364_b();
        }
        
        @Nonnull
        public SoundCategory func_184365_d() {
            return this.original.func_184365_d();
        }
        
        public boolean func_147657_c() {
            return this.original.func_147657_c();
        }
        
        public int func_147652_d() {
            return this.original.func_147652_d();
        }
        
        public float func_147655_f() {
            return this.original.func_147655_f();
        }
        
        public float func_147649_g() {
            return this.original.func_147649_g();
        }
        
        public float func_147654_h() {
            return this.original.func_147654_h();
        }
        
        public float func_147651_i() {
            return this.original.func_147651_i();
        }
        
        @Nonnull
        public ISound.AttenuationType func_147656_j() {
            return this.original.func_147656_j();
        }
    }
}
