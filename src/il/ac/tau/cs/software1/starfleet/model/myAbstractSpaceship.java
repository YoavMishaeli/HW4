package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {

    private static final int BASE_FIRE_POWER = 10;

	private final String name;
	private final int commissionYear;
	private final float maximalSpeed;
	private final Set<? extends CrewMember> crewMembers;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers) {
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
		this.crewMembers = crewMembers;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public int getCommissionYear() {
		return this.commissionYear;
	}

	@Override
	public float getMaximalSpeed() {
		return this.maximalSpeed;
	}

	@Override
	public int getFirePower() {
		return BASE_FIRE_POWER;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		return this.crewMembers;
	}

    @Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Spaceship)) {
			return false;
		}
		Spaceship other = (Spaceship) o;
		return Objects.equals(this.name, other.getName());
	}

    @Override
	public int hashCode() {
		return Objects.hashCode(this.name);
	}

    @Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(this.getClass().getSimpleName());
		sb.append("\n\tName=").append(this.getName());
		sb.append("\n\tCommissionYear=").append(this.getCommissionYear());
		sb.append("\n\tMaximalSpeed=").append(this.getMaximalSpeed());
		sb.append("\n\tFirePower=").append(this.getFirePower());
		sb.append("\n\tCrewMembers=").append(this.getCrewMembers().size());
		sb.append("\n\tAnnualMaintenanceCost=").append(this.getAnnualMaintenanceCost());
		return sb.toString();
	}
}



    

