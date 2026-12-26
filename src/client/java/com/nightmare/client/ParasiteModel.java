package com.nightmare.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class ParasiteModel extends EntityModel<ParasiteState> {
	private final ModelPart bug;
	private final ModelPart growth;

	public ParasiteModel(ModelPart root) {
		super(root);
		bug = root.getChild("bug");
		growth = root.getChild("growth");
	}

	public static LayerDefinition mesh() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition bug = root.addOrReplaceChild("bug", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		bug.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -2F, -5F, 6F, 4F, 5F),
				PartPose.offsetAndRotation(0F, 19F, -2F, 0F, 0F, 0F));
		bug.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(0, 40).addBox(-4F, -4F, 0F, 8F, 6F, 9F),
				PartPose.offsetAndRotation(0F, 19F, -1F, 0F, 0F, 0F));
		bug.addOrReplaceChild("leg_0", CubeListBuilder.create().texOffs(40, 20).addBox(-8F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(-8F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, -3F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("leg_1", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(7F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(3F, 19F, -3F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("leg_2", CubeListBuilder.create().texOffs(40, 20).addBox(-8F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(-8F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, 0F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("leg_3", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(7F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(3F, 19F, 0F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("leg_4", CubeListBuilder.create().texOffs(40, 20).addBox(-8F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(-8F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(-3F, 19F, 3F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("leg_5", CubeListBuilder.create().texOffs(40, 20).addBox(0F, -0.5F, -0.5F, 8F, 1F, 1F).texOffs(60, 20).addBox(7F, 0F, -0.5F, 1F, 5F, 1F),
				PartPose.offsetAndRotation(3F, 19F, 3F, 0F, 0F, 0.0F));
		bug.addOrReplaceChild("feeler_0", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -0.5F, -8F, 1F, 1F, 8F),
				PartPose.offsetAndRotation(-2F, 20F, -6F, 0.3F, 0.4F, 0F));
		bug.addOrReplaceChild("feeler_1", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -0.5F, -8F, 1F, 1F, 8F),
				PartPose.offsetAndRotation(0F, 20F, -6F, 0.3F, -0.0F, 0F));
		bug.addOrReplaceChild("feeler_2", CubeListBuilder.create().texOffs(40, 60).addBox(-0.5F, -0.5F, -8F, 1F, 1F, 8F),
				PartPose.offsetAndRotation(2F, 20F, -6F, 0.3F, -0.4F, 0F));
		PartDefinition growth = root.addOrReplaceChild("growth", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 24F, 0F, 0F, 0F, 0F));
		growth.addOrReplaceChild("t_0", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(-7F, -12F, 3F, 0.5F, -0.7F, -0.9F));
		growth.addOrReplaceChild("t_1", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(7F, -12F, 3F, 0.5F, 0.7F, 0.9F));
		growth.addOrReplaceChild("t_2", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(-7F, -8F, 6F, 0.2F, -0.4F, -1.3F));
		growth.addOrReplaceChild("t_3", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(7F, -8F, 6F, 0.2F, 0.4F, 1.3F));
		growth.addOrReplaceChild("t_4", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(-2F, -14F, 7F, -0.6F, 0F, -0.3F));
		growth.addOrReplaceChild("t_5", CubeListBuilder.create().texOffs(80, 60).addBox(-1F, -10F, -1F, 2F, 10F, 2F).texOffs(96, 60).addBox(-0.5F, -17F, -0.5F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(3F, -11F, 8F, -1.0F, 0F, 0.3F));
		growth.addOrReplaceChild("s_0", CubeListBuilder.create().texOffs(0, 70).addBox(-3.0F, -3.0F, -3.0F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(-8F, -9F, -2F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_1", CubeListBuilder.create().texOffs(0, 70).addBox(-2.5F, -2.5F, -2.5F, 5F, 5F, 5F),
				PartPose.offsetAndRotation(8F, -13F, 2F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_2", CubeListBuilder.create().texOffs(0, 70).addBox(-3.5F, -3.5F, -3.5F, 7F, 7F, 7F),
				PartPose.offsetAndRotation(2F, -7F, 8F, 0F, 0F, 0F));
		growth.addOrReplaceChild("s_3", CubeListBuilder.create().texOffs(0, 70).addBox(-2.0F, -2.0F, -2.0F, 4F, 4F, 4F),
				PartPose.offsetAndRotation(-5F, -15F, 5F, 0F, 0F, 0F));
		growth.addOrReplaceChild("rider", CubeListBuilder.create().texOffs(0, 40).addBox(-4F, -3F, -4F, 8F, 4F, 9F).texOffs(0, 0).addBox(-3F, -2F, -9F, 6F, 4F, 5F).texOffs(40, 20).addBox(-8F, 0F, -1F, 4F, 1F, 1F).texOffs(40, 20).addBox(4F, 0F, -1F, 4F, 1F, 1F).texOffs(60, 20).addBox(-9F, 0F, -1F, 1F, 7F, 1F).texOffs(60, 20).addBox(8F, 0F, -1F, 1F, 7F, 1F),
				PartPose.offsetAndRotation(0F, -17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	@Override
	public void setupAnim(ParasiteState state) {
		super.setupAnim(state);
		float age = state.ageInTicks;
		float walk = state.walkAnimationPos * 1.6F;
		float power = Math.max(state.walkAnimationSpeed, 0.15F);
		boolean latched = state.progress > 0.0F;

		// Riding a head until the change is complete, then it becomes part of the host.
		bug.visible = state.progress < 1.0F;
		if (latched) bug.y -= state.hostHeight * 16.0F - 3.0F;
		for (int i = 0; i < 6; i++) {
			ModelPart leg = bug.getChild("leg_" + i);
			float side = i % 2 == 0 ? -1.0F : 1.0F;
			leg.zRot += side * (latched ? 0.9F : -0.25F);
			leg.yRot += Mth.sin(walk + i * 2.1F) * power;
		}
		for (int i = 0; i < 3; i++) bug.getChild("feeler_" + i).xRot += Mth.sin(age * 0.6F + i * 2) * 0.4F;
		bug.getChild("abdomen").xRot += Mth.sin(age * 0.4F) * 0.12F;

		growth.visible = latched;
		float size = 0.2F + 0.8F * state.progress;
		growth.xScale = growth.zScale = state.hostWidth * size;
		growth.yScale = state.hostHeight * size;
		for (int i = 0; i < 6; i++) {
			ModelPart tentacle = growth.getChild("t_" + i);
			tentacle.xRot += Mth.sin(age * 0.21F + i) * 0.3F;
			tentacle.zRot += Mth.cos(age * 0.17F + i * 1.7F) * 0.25F;
		}
		for (int i = 0; i < 4; i++) {
			ModelPart sac = growth.getChild("s_" + i);
			sac.xScale = sac.yScale = sac.zScale = 1.0F + Mth.sin(age * 0.3F + i * 1.5F) * 0.15F;
		}
		growth.getChild("rider").visible = state.progress >= 1.0F;
	}
}
