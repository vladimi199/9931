package com.example.schedulemobile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.schedulemobile.data.ScheduleRepository
import com.example.schedulemobile.data.model.Group
import com.example.schedulemobile.data.model.ScheduleItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val groups: List<Group> = emptyList(),
    val selectedGroup: Group? = null,
    val schedule: List<ScheduleItem> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)

class MainViewModel : ViewModel() {

    private val repo = ScheduleRepository()

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun loadGroups() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            try {
                val groups: List<Group> = repo.getGroups()
                _state.update {
                    it.copy(
                        groups = groups,
                        selectedGroup = it.selectedGroup ?: groups.firstOrNull(),
                        loading = false
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        loading = false,
                        error = e.message ?: "Ошибка загрузки групп"
                    )
                }
            }
        }
    }

    fun selectGroup(group: Group) {
        _state.update { it.copy(selectedGroup = group) }
    }

    fun loadSchedule() {
        val groupId = _state.value.selectedGroup?.id ?: return
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            try {
                val schedule = repo.getSchedule(groupId)
                _state.update { it.copy(schedule = schedule, loading = false) }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        loading = false,
                        error = e.message ?: "Ошибка загрузки расписания"
                    )
                }
            }
        }
    }
}
