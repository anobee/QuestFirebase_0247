package com.example.questfirebase_0247.repositori

interface ContainerApp {
    val repositorySiswa: RepositorySiswa
}

class SiswaContainer : ContainerApp {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}
