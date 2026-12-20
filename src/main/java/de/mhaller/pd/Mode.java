package de.mhaller.pd;

/**
 * The behavioral mode of a prisoner.
 *
 * <p>
 * Referenced by the (currently disabled) experimental
 * {@code PunisherPrisoner} strategy; unused by the active strategies.
 * </p>
 *
 * @author Mike Haller
 */
enum Mode {
	/** Behaves cooperatively. */
	Cooperator,
	/** Behaves defectively. */
	Defector

}