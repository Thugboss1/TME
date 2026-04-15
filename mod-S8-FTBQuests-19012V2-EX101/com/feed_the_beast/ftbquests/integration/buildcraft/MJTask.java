// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.buildcraft;

import javax.annotation.Nonnull;
import buildcraft.api.mj.IMjConnector;
import buildcraft.api.mj.MjAPI;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import buildcraft.api.mj.IMjReceiver;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftbquests.quest.task.EnergyTask;

public class MJTask extends EnergyTask
{
    public static final ResourceLocation EMPTY_TEXTURE;
    public static final ResourceLocation FULL_TEXTURE;
    
    public MJTask(final Quest quest) {
        super(quest);
        this.value = 10000000000L;
    }
    
    @Override
    public TaskType getType() {
        return BuildCraftIntegration.MJ_TASK;
    }
    
    @Override
    public String getMaxProgressString() {
        return StringUtils.formatDouble(this.value / 1000000.0, true);
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.buildcraft_mj.text", new Object[] { StringUtils.formatDouble(this.value / 1000000.0, true) });
    }
    
    @Override
    public void drawScreen(@Nullable final TaskData data) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final Minecraft mc = Minecraft.func_71410_x();
        mc.func_110434_K().func_110577_a(MJTask.EMPTY_TEXTURE);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        double x = -0.5;
        double y = -0.5;
        double w = 1.0;
        double h = 1.0;
        double z = 0.0;
        buffer.func_181662_b(x, y + h, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + w, y + h, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + w, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        final double r = (data == null) ? 0.0 : (data.progress / (double)data.task.getMaxProgress());
        if (r > 0.0) {
            x -= 0.0078125;
            w += 0.015625;
            h = r * 30.0 / 32.0;
            y = 0.03125 + (1.0 - r) * 30.0 / 32.0 - 0.5;
            y -= 0.0078125;
            h += 0.015625;
            z = -0.003;
            final double u0 = 0.0;
            final double v0 = 0.03125 + 0.9375 * (1.0 - r);
            final double u2 = 1.0;
            final double v2 = 0.96875;
            mc.func_110434_K().func_110577_a(MJTask.FULL_TEXTURE);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(x, y + h, z).func_187315_a(u0, v2).func_181675_d();
            buffer.func_181662_b(x + w, y + h, z).func_187315_a(u2, v2).func_181675_d();
            buffer.func_181662_b(x + w, y, z).func_187315_a(u2, v0).func_181675_d();
            buffer.func_181662_b(x, y, z).func_187315_a(u0, v0).func_181675_d();
            tessellator.func_78381_a();
        }
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    static {
        EMPTY_TEXTURE = new ResourceLocation("ftbquests", "textures/tasks/fe_empty.png");
        FULL_TEXTURE = new ResourceLocation("ftbquests", "textures/tasks/fe_full.png");
    }
    
    public static class Data extends TaskData<MJTask> implements IMjReceiver
    {
        private Data(final MJTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public String getProgressString() {
            return StringUtils.formatDouble(this.progress / 1000000.0, true);
        }
        
        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == MjAPI.CAP_RECEIVER || capability == MjAPI.CAP_CONNECTOR;
        }
        
        @Nullable
        @Override
        public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == MjAPI.CAP_RECEIVER || capability == MjAPI.CAP_CONNECTOR) ? this : null);
        }
        
        public long getPowerRequested() {
            long add = ((MJTask)this.task).value - this.progress;
            if (((MJTask)this.task).maxInput > 0L) {
                add = Math.min(add, ((MJTask)this.task).maxInput);
            }
            return add;
        }
        
        public long receivePower(final long microJoules, final boolean simulate) {
            if (microJoules > 0L && !this.isComplete()) {
                final long add = Math.min(microJoules, this.getPowerRequested());
                if (add > 0L) {
                    if (!simulate) {
                        this.addProgress(add);
                    }
                    return microJoules - add;
                }
            }
            return microJoules;
        }
        
        public boolean canConnect(@Nonnull final IMjConnector other) {
            return true;
        }
    }
}
