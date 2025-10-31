package ro.gearmaniacs.teamcode

abstract class WSubsystem {
    abstract fun periodic()
    abstract fun read()
    abstract fun write()
    abstract fun reset()
}
