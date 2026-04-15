// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class FireworksHelper
{
    private FireworksHelper() {
    }
    
    public static ItemStack getFireworksStack(final int flightDuration, final Explosion... explosions) {
        final NBTTagCompound tags = new NBTTagCompound();
        final NBTTagCompound fireworksTag = new NBTTagCompound();
        final NBTTagList explosionsList = new NBTTagList();
        if (explosions != null) {
            for (final Explosion e : explosions) {
                if (e != null) {
                    explosionsList.func_74742_a((NBTBase)e.getTagCompound());
                }
            }
        }
        fireworksTag.func_74774_a("Flight", (byte)MathHelper.clamp(flightDuration, 0, 3));
        fireworksTag.func_74782_a("Explosions", (NBTBase)explosionsList);
        tags.func_74782_a("Fireworks", (NBTBase)fireworksTag);
        final ItemStack stack = new ItemStack(Items.field_151152_bP);
        stack.func_77982_d(tags);
        return stack;
    }
    
    public static ItemStack getRandomFireworks(final int flightDuration, int explosions, final int primaryColors, final int fadeColors) {
        explosions = MathHelper.clamp(explosions, 0, Integer.MAX_VALUE);
        final Explosion[] explosionsArray = new Explosion[explosions];
        for (int i = 0; i < explosions; ++i) {
            explosionsArray[i] = Explosion.getRandom(primaryColors, fadeColors);
        }
        return getFireworksStack(flightDuration, explosionsArray);
    }
    
    public static final class Explosion
    {
        private boolean twinkle;
        private boolean trail;
        private List<Integer> primaryColors;
        private List<Integer> fadeColors;
        private Type type;
        
        public Explosion() {
            this.twinkle = false;
            this.trail = false;
            this.primaryColors = new ArrayList<Integer>();
            this.fadeColors = new ArrayList<Integer>();
            this.type = Type.BALL;
        }
        
        public static Explosion getRandom(int primaryColors, int fadeColors) {
            primaryColors = MathHelper.clamp(primaryColors, 1, Integer.MAX_VALUE);
            fadeColors = MathHelper.clamp(fadeColors, 1, Integer.MAX_VALUE);
            final Explosion e = new Explosion();
            final int v;
            switch (v = MathHelper.RANDOM.nextInt(4)) {
                case 0:
                case 2: {
                    e.setTwinkle(true);
                    if (v == 0) {
                        break;
                    }
                }
                case 1: {
                    e.setTrail(true);
                    break;
                }
            }
            e.setType(MathHelper.RANDOM.nextInt(5));
            for (int i = 0; i < primaryColors; ++i) {
                final Color color = new Color(Color.HSBtoRGB(MathHelper.RANDOM.nextFloat() * 360.0f, MathHelper.RANDOM.nextFloat() * 0.15f + 0.8f, 0.85f));
                e.addPrimaryColor(color.getRed(), color.getGreen(), color.getBlue());
            }
            for (int i = 0; i < fadeColors; ++i) {
                final Color color = new Color(Color.HSBtoRGB(MathHelper.RANDOM.nextFloat() * 360.0f, MathHelper.RANDOM.nextFloat() * 0.15f + 0.8f, 0.85f));
                e.addFadeColor(color.getRed(), color.getGreen(), color.getBlue());
            }
            return e;
        }
        
        public Explosion setTwinkle(final boolean twinkle) {
            this.twinkle = twinkle;
            return this;
        }
        
        public Explosion setTrail(final boolean trail) {
            this.trail = trail;
            return this;
        }
        
        public Explosion setType(final Type type) {
            this.type = type;
            return this;
        }
        
        public Explosion setType(final int type) {
            this.setType(Type.values()[MathHelper.clamp(type, 0, Type.values().length - 1)]);
            return this;
        }
        
        public Explosion addPrimaryColor(final int red, final int green, final int blue) {
            this.primaryColors.add((red << 16) + (green << 8) + blue);
            return this;
        }
        
        public Explosion addFadeColor(final int red, final int green, final int blue) {
            this.fadeColors.add((red << 16) + (green << 8) + blue);
            return this;
        }
        
        public NBTTagCompound getTagCompound() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("Flicker", this.twinkle);
            tag.func_74757_a("Trail", this.trail);
            tag.func_74774_a("Type", (byte)this.type.ordinal());
            int[] colorArray = new int[this.primaryColors.size()];
            for (int i = 0; i < this.primaryColors.size(); ++i) {
                colorArray[i] = this.primaryColors.get(i);
            }
            tag.func_74783_a("Colors", colorArray);
            colorArray = new int[this.fadeColors.size()];
            for (int i = 0; i < this.fadeColors.size(); ++i) {
                colorArray[i] = this.fadeColors.get(i);
            }
            tag.func_74783_a("FadeColors", colorArray);
            return tag;
        }
        
        public ItemStack getFireworkStarStack() {
            final NBTTagCompound tags = new NBTTagCompound();
            final NBTTagCompound explosionTag = this.getTagCompound();
            tags.func_74782_a("Explosion", (NBTBase)explosionTag);
            final ItemStack stack = new ItemStack(Items.field_151154_bQ);
            stack.func_77982_d(tags);
            return stack;
        }
        
        public enum Type
        {
            BALL, 
            LARGE_BALL, 
            STAR, 
            CREEPER, 
            BURST;
        }
    }
}
