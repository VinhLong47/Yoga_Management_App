package com.example.yogamanagementappmvvm.data.remote

import com.example.yogamanagementappmvvm.data.local.model.YogaCourse
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseAppDatabase @Inject constructor(private val firestore: FirebaseFirestore) {
    private val coursesCollection = firestore.collection("yogaCourses")

    suspend fun uploadCourse(course: YogaCourse) {
            coursesCollection.document(course.id.toString()).set(course).await()
    }

    suspend fun updateCourse(course: YogaCourse) {
            coursesCollection.document(course.id.toString()).set(course).await()
    }

    suspend fun deleteCourse(courseId: String) {
            coursesCollection.document(courseId.toString()).delete().await()
    }

}
