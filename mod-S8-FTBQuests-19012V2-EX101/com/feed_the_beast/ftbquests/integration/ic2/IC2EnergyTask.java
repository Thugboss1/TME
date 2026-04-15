// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.ic2;

import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import net.minecraft.world.World;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftbquests.quest.task.EnergyTask;

public class IC2EnergyTask extends EnergyTask
{
    public static final ResourceLocation EMPTY_TEXTURE;
    public static final ResourceLocation FULL_TEXTURE;
    
    public IC2EnergyTask(final Quest quest) {
        super(quest);
    }
    
    @Override
    public TaskType getType() {
        return IC2Integration.EU_TASK;
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.ic2_energy.text", new Object[] { StringUtils.formatDouble((double)this.value, true) });
    }
    
    @Override
    public Class<? extends TileTaskScreenCore> getScreenCoreClass() {
        return TileTaskScreenCoreIC2.class;
    }
    
    @Override
    public Class<? extends TileTaskScreenPart> getScreenPartClass() {
        return TileTaskScreenPartIC2.class;
    }
    
    @Override
    public TileTaskScreenCore createScreenCore(final World world) {
        return new TileTaskScreenCoreIC2();
    }
    
    @Override
    public TileTaskScreenPart createScreenPart(final World world) {
        return new TileTaskScreenPartIC2();
    }
    
    @Override
    public void drawScreen(@Nullable final TaskData data) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final Minecraft mc = Minecraft.func_71410_x();
        mc.func_110434_K().func_110577_a(IC2EnergyTask.EMPTY_TEXTURE);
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
            y = 0.09375 + (1.0 - r) * 26.0 / 32.0 - 0.5;
            h = r * 26.0 / 32.0;
            y -= 0.0078125;
            h += 0.015625;
            z = 0.003;
            final double u0 = 0.0;
            final double v0 = 0.09375 + 0.8125 * (1.0 - r);
            final double u2 = 1.0;
            final double v2 = 0.90625;
            mc.func_110434_K().func_110577_a(IC2EnergyTask.FULL_TEXTURE);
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
        EMPTY_TEXTURE = new ResourceLocation("ftbquests", "textures/tasks/ic2_empty.png");
        FULL_TEXTURE = new ResourceLocation("ftbquests", "textures/tasks/ic2_full.png");
    }
    
    public static class Data extends TaskData<IC2EnergyTask>
    {
        private Data(final IC2EnergyTask task, final QuestData data) {
            super(task, data);
        }
        
        public double injectEnergy(final double amount) {
            if (amount > 0.0 && !this.isComplete()) {
                double add = Math.min(amount, (double)(((IC2EnergyTask)this.task).value - this.progress));
                if (((IC2EnergyTask)this.task).maxInput > 0L) {
                    add = Math.min(add, (double)((IC2EnergyTask)this.task).maxInput);
                }
                if (add > 0.0) {
                    this.addProgress((long)add);
                    return amount - add;
                }
            }
            return amount;
        }
    }
}
